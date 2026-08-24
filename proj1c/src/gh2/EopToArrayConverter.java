package gh2;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.*;
import java.util.*;
import java.util.zip.GZIPInputStream;

public class EopToArrayConverter {

    public static void main(String[] args) throws Exception {
        // ===========================================================
        // ★★★ 请在这里修改为您的 EOP 文件绝对路径 ★★★
        // ===========================================================
        String filePath = "C:\\Users\\21100\\Downloads\\aLIEz-ALDNOAH-ZERO.eop";

        final int TARGET_ROWS = 384;
        System.out.println("▶ 读取 EOP 文件: " + filePath);

        // 1. 读取文件并检测 GZip 压缩
        InputStream inputStream = new FileInputStream(filePath);
        PushbackInputStream pushbackStream = new PushbackInputStream(inputStream, 2);
        byte[] header = new byte[2];
        pushbackStream.read(header);
        pushbackStream.unread(header);
        boolean isGzip = (header[0] == (byte) 0x1F && header[1] == (byte) 0x8B);

        InputStream xmlStream;
        if (isGzip) {
            xmlStream = new GZIPInputStream(pushbackStream);
            System.out.println("▶ 检测到 GZip 压缩，自动解压...");
        } else {
            xmlStream = pushbackStream;
            System.out.println("▶ 检测到纯 XML 格式...");
        }

        // 2. 包装为 BufferedInputStream，以便处理 BOM
        BufferedInputStream bis = new BufferedInputStream(xmlStream);
        bis.mark(4);
        // 检测 UTF-8 BOM (EF BB BF)
        byte[] bom = new byte[3];
        int readBytes = bis.read(bom, 0, 3);
        if (readBytes == 3 && bom[0] == (byte) 0xEF && bom[1] == (byte) 0xBB && bom[2] == (byte) 0xBF) {
            System.out.println("▶ 检测到 UTF-8 BOM，已跳过");
        } else {
            bis.reset(); // 回退
        }

        // 3. 解析 XML（带异常捕获，帮助诊断）
        Document doc;
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            InputSource source = new InputSource(bis);
            source.setEncoding("UTF-8");
            doc = builder.parse(source);
        } catch (SAXException | IOException e) {
            System.err.println("❌ XML 解析失败，请检查文件是否为有效的 EOP 格式。");
            System.err.println("错误信息: " + e.getMessage());

            // ★★★ 使用独立的文件流打印头部，避免 bis.reset() 异常 ★★★
            System.err.println("▶ 文件开头 200 个字节（十六进制）:");
            try (FileInputStream debugStream = new FileInputStream(filePath)) {
                byte[] raw = new byte[200];
                int len = debugStream.read(raw, 0, 200);
                if (len > 0) {
                    StringBuilder hex = new StringBuilder();
                    for (int i = 0; i < len; i++) {
                        hex.append(String.format("%02X ", raw[i]));
                        if ((i + 1) % 16 == 0) hex.append("\n");
                    }
                    System.err.println(hex.toString());
                    // 尝试打印为字符串（可能乱码，仅供参考）
                    String preview = new String(raw, 0, len, "UTF-8");
                    System.err.println("▶ 字符预览: " + preview.substring(0, Math.min(100, preview.length())));
                }
            } catch (IOException ex) {
                System.err.println("无法读取文件头部: " + ex.getMessage());
            }
            return;
        }

        // 4. 获取所有音符节点
        NodeList noteNodes = doc.getElementsByTagName("Note");
        if (noteNodes.getLength() == 0) {
            noteNodes = doc.getElementsByTagName("note");
        }
        if (noteNodes.getLength() == 0) {
            System.out.println("❌ 未找到任何 <Note> 或 <note> 标签！");
            return;
        }

        // 5. 提取音符信息
        List<EopNote> notes = new ArrayList<>();
        long maxEndTime = 0;

        for (int i = 0; i < noteNodes.getLength(); i++) {
            org.w3c.dom.Element el = (org.w3c.dom.Element) noteNodes.item(i);
            String trackStr = el.getAttribute("track");
            String pitchStr = el.getAttribute("pitch");
            String startStr = el.getAttribute("startTime");
            String durationStr = el.getAttribute("duration");

            if (durationStr.isEmpty()) {
                String endStr = el.getAttribute("endTime");
                if (!endStr.isEmpty()) {
                    long start = Long.parseLong(startStr);
                    long end = Long.parseLong(endStr);
                    durationStr = String.valueOf(end - start);
                }
            }

            if (trackStr.isEmpty() || pitchStr.isEmpty() || startStr.isEmpty() || durationStr.isEmpty()) {
                continue;
            }

            int track = Integer.parseInt(trackStr);
            int pitch = Integer.parseInt(pitchStr);
            long start = Long.parseLong(startStr);
            long duration = Long.parseLong(durationStr);
            long end = start + duration;

            if (pitch <= 0 || duration <= 0) continue;

            notes.add(new EopNote(track, pitch, start, end));
            if (end > maxEndTime) maxEndTime = end;
        }

        if (notes.isEmpty()) {
            System.out.println("❌ 解析出的有效音符为 0 个！");
            return;
        }

        System.out.println("▶ 有效音符数: " + notes.size());
        System.out.println("▶ 总时长 (ms): " + maxEndTime);

        // 6. 自动选择主旋律轨道
        Map<Integer, Integer> trackCount = new HashMap<>();
        for (EopNote n : notes) {
            trackCount.put(n.track, trackCount.getOrDefault(n.track, 0) + 1);
        }
        List<Integer> sortedTracks = new ArrayList<>(trackCount.keySet());
        sortedTracks.sort((a, b) -> Integer.compare(trackCount.get(b), trackCount.get(a)));

        int ch0 = sortedTracks.get(0);
        int ch1 = (sortedTracks.size() > 1) ? sortedTracks.get(1) : -1;

        System.out.println("▶ 主旋律轨道: " + ch0 + " (音符数: " + trackCount.get(ch0) + ")");
        if (ch1 != -1 && trackCount.get(ch1) > 0) {
            System.out.println("▶ 第二旋律轨道: " + ch1 + " (音符数: " + trackCount.get(ch1) + ")");
        } else {
            ch1 = -1;
            System.out.println("▶ 第二旋律轨道: 无");
        }

        // 7. 初始化结果
        int[][] result = new int[TARGET_ROWS][2];
        double scale = maxEndTime / (double) TARGET_ROWS;
        notes.sort(Comparator.comparingLong(a -> a.start));

        for (EopNote note : notes) {
            int col;
            if (note.track == ch0) col = 0;
            else if (note.track == ch1) col = 1;
            else continue;

            int startRow = (int) (note.start / scale);
            int endRow = (int) (note.end / scale);
            if (startRow >= TARGET_ROWS) continue;
            if (endRow >= TARGET_ROWS) endRow = TARGET_ROWS - 1;
            if (endRow <= startRow) endRow = startRow + 1;
            if (endRow >= TARGET_ROWS) endRow = TARGET_ROWS - 1;

            if (note.pitch > result[startRow][col]) {
                result[startRow][col] = note.pitch;
            }
            for (int r = startRow + 1; r <= endRow; r++) {
                if (result[r][col] == 0) {
                    result[r][col] = -1;
                }
            }
        }

        // 8. 输出
        System.out.println("\n转换完成！输出 384 行数组：\n");
        System.out.println("int[][] array = {");
        for (int i = 0; i < TARGET_ROWS; i++) {
            System.out.print("    {" + result[i][0] + ", " + result[i][1] + "}");
            if (i < TARGET_ROWS - 1) System.out.print(",");
            System.out.println();
        }
        System.out.println("};");
    }

    static class EopNote {
        int track;
        int pitch;
        long start;
        long end;
        EopNote(int track, int pitch, long start, long end) {
            this.track = track;
            this.pitch = pitch;
            this.start = start;
            this.end = end;
        }
    }
}