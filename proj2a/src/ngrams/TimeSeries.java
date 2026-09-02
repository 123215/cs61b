package ngrams;

import java.util.*;

/**
 * An object for mapping a year number (e.g. 1996) to numerical data. Provides
 * utility methods useful for data analysis.
 *
 * @author Josh Hug
 */
public class TimeSeries extends TreeMap<Integer, Double> {

    /** If it helps speed up your code, you can assume year arguments to your NGramMap
     * are between 1400 and 2100. We've stored these values as the constants
     * MIN_YEAR and MAX_YEAR here. */
    public static final int MIN_YEAR = 1400;
    public static final int MAX_YEAR = 2100;
    /**
     * Constructs a new empty TimeSeries.
     */
    public TimeSeries() {
        super();
    }

    /**
     * Creates a copy of TS, but only between STARTYEAR and ENDYEAR,
     * inclusive of both end points.
     */
    public TimeSeries(TimeSeries ts, int startYear, int endYear) {
        super();
        // TODO: Fill in this constructor.
        for (int i:ts.keySet()){
            if (i>=startYear && i<=endYear){
            put(i,ts.get(i));
            }
        }
    }

    /**
     * Returns all years for this TimeSeries (in any order).
     */
    public List<Integer> years() {
        // TODO: Fill in this method.
        List<Integer> keys=new ArrayList<>();
        for (int i:keySet()){
            keys.add(i);
        }
        return keys;
    }

    /**
     * Returns all data for this TimeSeries (in any order).
     * Must be in the same order as years().
     */
    public List<Double> data() {
        // TODO: Fill in this method.
        List<Double> values=new ArrayList<>();
        for (int i:keySet()){
            values.add(get(i));
        }
        return values;
    }

    /**
     * Returns the year-wise sum of this TimeSeries with the given TS. In other words, for
     * each year, sum the data from this TimeSeries with the data from TS. Should return a
     * new TimeSeries (does not modify this TimeSeries).
     *
     * If both TimeSeries don't contain any years, return an empty TimeSeries.
     * If one TimeSeries contains a year that the other one doesn't, the returned TimeSeries
     * should store the value from the TimeSeries that contains that year.
     */
    public TimeSeries plus(TimeSeries ts) {
        // TODO: Fill in this method
        TimeSeries tmap = new TimeSeries();
        Iterator<Integer> s1=keySet().iterator();
        Iterator<Integer> s2=ts.keySet().iterator();
        Integer i=s1.hasNext()? s1.next():null;
        Integer j=s2.hasNext()? s2.next():null;
        while (i!=null || j!=null){
            if (i==null){
                tmap.put(j,ts.get(j));
                j=s2.hasNext()? s2.next():null;
            }else if (j==null){
                tmap.put(i,get(i));
                i=s1.hasNext()? s1.next():null;
            }else{
            if (i>j) {
                tmap.put(j,ts.get(j));
                j=s2.hasNext()? s2.next():null;
            }else if (i<j){
                tmap.put(i,get(i));
                i=s1.hasNext()? s1.next():null;
            }else{
                tmap.put(i,get(i)+ts.get(j));
                i=s1.hasNext()? s1.next():null;
                j=s2.hasNext()? s2.next():null;
            }
        }}
        return tmap;
    }

    /**
     * Returns the quotient of the value for each year this TimeSeries divided by the
     * value for the same year in TS. Should return a new TimeSeries (does not modify this
     * TimeSeries).
     *
     * If TS is missing a year that exists in this TimeSeries, throw an
     * IllegalArgumentException.
     * If TS has a year that is not in this TimeSeries, ignore it.
     */
    public TimeSeries dividedBy(TimeSeries ts) {
        // TODO: Fill in this method.
        TimeSeries tmap = new TimeSeries();
        Iterator<Integer> s1=keySet().iterator();
        Iterator<Integer> s2=ts.keySet().iterator();
        Integer i=s1.hasNext()? s1.next():null;
        Integer j=s2.hasNext()? s2.next():null;
        while (i!=null || j!=null){
            if (i==null){
                j=s2.hasNext()? s2.next():null;
            }else if (j==null){
                throw new IllegalArgumentException();
            }else{
                if (i>j) {
                    j=s2.hasNext()? s2.next():null;
                }else if (i<j){
                    throw new IllegalArgumentException();
                }else{
                    tmap.put(i,get(i)/ts.get(j));
                    i=s1.hasNext()? s1.next():null;
                    j=s2.hasNext()? s2.next():null;
                }
            }}
        return tmap;
    }

    // TODO: Add any private helper methods.
    // TODO: Remove all TODO comments before submitting.
}
