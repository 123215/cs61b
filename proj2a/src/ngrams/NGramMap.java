package ngrams;

import edu.princeton.cs.algs4.In;
import org.antlr.v4.runtime.tree.Tree;

import java.util.Collection;
import java.util.TreeMap;

import static ngrams.TimeSeries.MAX_YEAR;
import static ngrams.TimeSeries.MIN_YEAR;

/**
 * An object that provides utility methods for making queries on the
 * Google NGrams dataset (or a subset thereof).
 *
 * An NGramMap stores pertinent data from a "words file" and a "counts
 * file". It is not a map in the strict sense, but it does provide additional
 * functionality.
 *
 * @author Josh Hug
 */
public class NGramMap {

    // TODO: Add any necessary static/instance variables.
    public In in1;
    public In in2;
    public TreeMap<String,TimeSeries> wordmap=new TreeMap<>();
    public TimeSeries time=new TimeSeries();
    /**
     * Constructs an NGramMap from WORDSFILENAME and COUNTSFILENAME.
     */
    public NGramMap(String wordsFilename, String countsFilename) {
        // TODO: Fill in this constructor. See the "NGramMap Tips" section of the spec for help.
        int i=0;
        in1=new In(wordsFilename);
        in2=new In(countsFilename);
        TimeSeries wordtime=new TimeSeries();
        String preword=null;
        while (!in1.isEmpty()){
            i+=1;
            String nextline= in1.readLine();
            String[] splitline=nextline.split("\t");
            String word=splitline[0];
            if (i>=2){
                if (!word.equals(preword)){
                    wordmap.put(preword,wordtime);
                    wordtime=new TimeSeries();
                }
            }
            wordtime.put(Integer.parseInt(splitline[1]),Double.parseDouble(splitline[2]));
            preword=splitline[0];
        }
        while (!in2.isEmpty()){
            i+=1;
            String nextline= in2.readLine();
            String[] splitline=nextline.split(",");
            Integer year=Integer.parseInt(splitline[0]);
            Double total=Double.parseDouble(splitline[1]);
            time.put(year,total);
        }
    }

    /**
     * Provides the history of WORD between STARTYEAR and ENDYEAR, inclusive of both ends. The
     * returned TimeSeries should be a copy, not a link to this NGramMap's TimeSeries. In other
     * words, changes made to the object returned by this function should not also affect the
     * NGramMap. This is also known as a "defensive copy". If the word is not in the data files,
     * returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word, int startYear, int endYear) {
        // TODO: Fill in this method.
        TimeSeries wordhistory=new TimeSeries(wordmap.get(word),startYear,endYear);
        return wordhistory;
    }

    /**
     * Provides the history of WORD. The returned TimeSeries should be a copy, not a link to this
     * NGramMap's TimeSeries. In other words, changes made to the object returned by this function
     * should not also affect the NGramMap. This is also known as a "defensive copy". If the word
     * is not in the data files, returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word) {
        // TODO: Fill in this method.
        TimeSeries wordhistory=wordmap.get(word);
        return wordhistory;
    }

    /**
     * Returns a defensive copy of the total number of words recorded per year in all volumes.
     */
    public TimeSeries totalCountHistory() {
        // TODO: Fill in this method.
        return time;
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD between STARTYEAR
     * and ENDYEAR, inclusive of both ends. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        // TODO: Fill in this method,
        TimeSeries splittime=new TimeSeries(time,startYear,endYear);
        TimeSeries splitwordtime=new TimeSeries(wordmap.get(word),startYear,endYear);
        return splitwordtime.dividedBy(splittime);
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD compared to all
     * words recorded in that year. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word) {
        // TODO: Fill in this method.
        return wordmap.get(word).dividedBy(time);
    }

    /**
     * Provides the summed relative frequency per year of all words in WORDS between STARTYEAR and
     * ENDYEAR, inclusive of both ends. If a word does not exist in this time frame, ignore it
     * rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words,
                                          int startYear, int endYear) {
        // TODO: Fill in this method.
        TimeSeries totalword=new TimeSeries();
        for (String word:words){
            TimeSeries t=new TimeSeries(wordmap.get(word),startYear,endYear);
            totalword=totalword.plus(t);
        }
        return totalword.dividedBy(new TimeSeries(time,startYear,endYear));
    }

    /**
     * Returns the summed relative frequency per year of all words in WORDS. If a word does not
     * exist in this time frame, ignore it rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words) {
        // TODO: Fill in this method.
        TimeSeries totalword=new TimeSeries();
        for (String word:words){
            totalword.plus(wordmap.get(word));
        }
        return totalword.dividedBy(time);
    }

    // TODO: Add any private helper methods.
    // TODO: Remove all TODO comments before submitting.
}
