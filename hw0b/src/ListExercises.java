import java.util.ArrayList;
import java.util.List;

public class ListExercises {

    /** Returns the total sum in a list of integers */
	public static int sum(List<Integer> L) {
        // TODO: Fill in this function.
        int s=0;
        if (L==null){
            return 0;
        }
        for (int i:L){
            s+=i;
        }
        return s;
    }

    /** Returns a list containing the even numbers of the given list */
    public static List<Integer> evens(List<Integer> L) {
        // TODO: Fill in this function.
        List<Integer> nl=new ArrayList<>();
        for (int i:L){
            if (i%2==0){
                nl.add(i);
            }
        }
        return nl;
    }

    /** Returns a list containing the common item of the two given lists */
    public static List<Integer> common(List<Integer> L1, List<Integer> L2) {
        // TODO: Fill in this function.
        List<Integer> coml=new ArrayList<>();
        for (int i:L1){
            for (int j:L2){
                if (i==j){
                    coml.add(i);
                }
            }
        }
        return coml;
    }


    /** Returns the number of occurrences of the given character in a list of strings. */
    public static int countOccurrencesOfC(List<String> words, char c) {
        // TODO: Fill in this function.
        int cnt=0;
        for (String i:words){
            for (int j=0;j<=i.length()-1;j++){
            char s=i.charAt(j);
            if (c==s){
                cnt+=1;
            }
        }
        }
        return cnt;
    }
}
