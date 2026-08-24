/* Imports the required audio library from the
 * edu.princeton.cs.algs4 package. */
import deque.ArrayDeque61B;
import edu.princeton.cs.algs4.StdAudio;
import org.junit.jupiter.api.Test;
import gh2.GuitarString;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Tests the GuitarString class.
 *  @author Josh Hug
 */
public class TestGuitarString  {
    int[][] pianoRoll = {
            {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {52, 52},    {-1, -1},
            {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {-1, -1},    {57, 57},    {-1, -1},    {-1, -1},    {57, 57},    {55, 55},
            {-1, -1},    {54, 54},    {52, 52},    {-1, -1},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {55, 55},    {55, 55},
            {-1, -1},    {-1, -1},    {55, 55},    {57, 57},    {59, 59},    {-1, -1},    {-1, -1},    {0, 0},    {0, 0},    {0, 0},
            {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},    {0, 0},
            {59, 59},    {59, 59},    {47, 47},    {60, 60},    {48, 48},    {60, 60},    {48, 60},    {57, 57},    {45, 57},    {57, 45},
            {59, 59},    {50, 50},    {-1, 59},    {59, 50},    {47, 59},    {59, 59},    {59, 47},    {60, 60},    {48, 48},    {60, 48},
            {48, 60},    {57, 57},    {57, 57},    {57, 57},    {59, 45},    {50, 59},    {50, 50},    {59, 59},    {60, 55},    {60, 59},
            {60, 64},    {62, 55},    {62, 59},    {50, 64},    {62, 59},    {60, 55},    {60, 64},    {60, 64},    {59, 55},    {59, 59},
            {47, 64},    {60, 60},    {48, 48},    {60, 60},    {60, 60},    {62, 62},    {62, 62},    {50, 50},    {62, 62},    {43, 43},
            {55, 55},    {55, 55},    {57, 57},    {57, 57},    {-1, -1},    {52, 52},    {-1, -1},    {-1, -1},    {52, 52},    {55, 55},
            {-1, -1},    {55, 55},    {57, 57},    {-1, -1},    {-1, -1},    {57, 57},    {55, 55},    {54, 54},    {-1, -1},    {52, 52},
            {-1, -1},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {55, 55},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},
            {57, 57},    {59, 59},    {-1, -1},    {52, 52},    {-1, -1},    {-1, -1},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},
            {57, 57},    {-1, -1},    {-1, -1},    {57, 57},    {-1, -1},    {54, 54},    {-1, -1},    {52, 52},    {-1, -1},    {52, 52},
            {55, 55},    {-1, -1},    {-1, -1},    {55, 55},    {55, 55},    {-1, -1},    {55, 55},    {57, 57},    {-1, -1},    {59, 59},
            {-1, -1},    {52, 52},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},    {57, 57},    {-1, -1},
            {57, 57},    {55, 55},    {-1, -1},    {54, 54},    {-1, -1},    {52, 52},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},
            {-1, -1},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},    {57, 57},    {-1, -1},    {59, 59},    {60, 60},    {48, 48},
            {60, 60},    {60, 60},    {62, 62},    {62, 62},    {62, 62},    {60, 60},    {45, 45},    {60, 60},    {60, 60},    {59, 59},
            {59, 59},    {59, 59},    {60, 60},    {60, 60},    {48, 48},    {60, 60},    {62, 62},    {62, 62},    {62, 62},    {55, 55},
            {55, 55},    {43, 43},    {55, 55},    {-1, -1},    {0, 0},    {59, 50},    {52, 52},    {-1, -1},    {-1, -1},    {55, 55},
            {-1, -1},    {-1, -1},    {55, 55},    {57, 57},    {-1, -1},    {-1, -1},    {57, 57},    {-1, -1},    {54, 54},    {-1, -1},
            {52, 52},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},    {55, 55},    {-1, -1},    {55, 55},
            {57, 57},    {-1, -1},    {59, 59},    {-1, -1},    {52, 52},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {-1, -1},
            {55, 55},    {57, 57},    {-1, -1},    {57, 57},    {55, 55},    {-1, -1},    {54, 54},    {-1, -1},    {52, 52},    {-1, -1},
            {52, 52},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},    {-1, -1},    {-1, -1},    {55, 55},    {57, 57},    {-1, -1},
            {59, 59},    {52, 52},    {-1, -1},    {-1, -1},    {52, 52},    {55, 55},    {-1, -1},    {55, 55},    {57, 57},    {-1, -1},
            {-1, -1},    {57, 57},    {55, 55},    {-1, -1},    {-1, -1},    {59, 59},    {47, 47},    {59, 59},    {59, 59},    {59, 59},
            {59, 59},    {59, 59},    {60, 60},    {60, 60},    {52, 52},    {60, 60},    {60, 60},    {60, 60},    {60, 60},    {-1, -1},
            {0, 0},    {0, 0},    {0, 0}};


    ArrayDeque61B<GuitarString> gs=new ArrayDeque61B<>();
    ArrayDeque61B<Integer> song=new ArrayDeque61B<>();
    String content;
    double CONCERT_A;
    @Test
    public void testPluckTheAString() {
        GuitarString aString=null;
        for (double i=0;i<=30;i++) {
            CONCERT_A = 440;
            double c=CONCERT_A * Math.pow(2, i / 12.0);
            aString = new GuitarString(c);
            gs.addLast(aString);
        }
        int prei1=pianoRoll[0][0];
        int prei2=pianoRoll[0][0];
        for (int[] i:pianoRoll){
            int pi1=i[0];
            int pi2=i[1];
            if (pi1==-1){
                pi1=prei1;
            }
            if (pi2==-1){
                pi2=prei2;
            }
            play(gs.get(pi1-69),2);
            play(gs.get(pi2-69),2);
            prei1=i[0];
            prei2=i[1];
        }
    }

    public void play(GuitarString g,int speed){
        g.pluck();
        for (int i = 0; i < 20000/speed; i += 1) {
            StdAudio.play(g.sample());
            g.tic();
        }
    }

    @Test
    public void testSample() {
        GuitarString s = new GuitarString(100);
        assertThat(s.sample()).isEqualTo(0.0);
        assertThat(s.sample()).isEqualTo(0.0);
        assertThat(s.sample()).isEqualTo(0.0);
        s.pluck();

        double sample = s.sample();
        assertWithMessage("After plucking, your samples should not be 0").that(sample).isNotEqualTo(0);

        String errorMsg = "Sample should not change the state of your string";
        assertWithMessage(errorMsg).that(s.sample()).isWithin(0.0).of(sample);
        assertWithMessage(errorMsg).that(s.sample()).isWithin(0.0).of(sample);
    }

    @Test
    public void testTic() {
        GuitarString s = new GuitarString(100);
        assertThat(s.sample()).isEqualTo(0.0);
        assertThat(s.sample()).isEqualTo(0.0);
        assertThat(s.sample()).isEqualTo(0.0);
        s.pluck();

        double sample1 = s.sample();
        assertWithMessage("After plucking, your samples should not be 0").that(sample1).isNotEqualTo(0);

        s.tic();
        String errorMsg = "After tic(), your samples should not stay the same";
        assertWithMessage(errorMsg).that(s.sample()).isNotEqualTo(sample1);
    }

    @Test
    public void testTicCalculations() {
        // Create a GuitarString of frequency 11025, which
        // is a Deque61B of length 4.
        GuitarString s = new GuitarString(11025);
        s.pluck();

        // Record the front four values, ticcing as we go.
        double s1 = s.sample();
        s.tic();
        double s2 = s.sample();
        s.tic();
        double s3 = s.sample();
        s.tic();
        double s4 = s.sample();

        // If we tic once more, it should be equal to 0.996*0.5*(s1 + s2)
        s.tic();

        double s5 = s.sample();
        double expected = 0.996 * 0.5 * (s1 + s2);

        // Check that new sample is correct, using tolerance of 0.001.
        String errorMsg = "Wrong tic value. Try running the testTic method in TestGuitarString.java";
        assertWithMessage(errorMsg).that(s5).isWithin(0.001).of(expected);
    }
}

