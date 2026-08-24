import java.util.ArrayList;
import java.util.List;

public class JavaExercises {

    /** Returns an array [1, 2, 3, 4, 5, 6] */
    public static int[] makeDice() {
        // TODO: Fill in this function.
        int[] array={1,2,3,4,5,6};
        return array;
    }

    /** Returns the order depending on the customer.
     *  If the customer is Ergun, return ["beyti", "pizza", "hamburger", "tea"].
     *  If the customer is Erik, return ["sushi", "pasta", "avocado", "coffee"].
     *  In any other case, return an empty String[] of size 3. */
    public static String[] takeOrder(String customer) {
        // TODO: Fill in this function.
        String[] stri;
        if (customer.equals("Ergun")){
            stri=new String[]{"beyti", "pizza", "hamburger", "tea"};
        }else if (customer.equals("Erik")){
            stri=new String[]{"sushi", "pasta", "avocado", "coffee"};
        }else{
            stri=new String[3];
        }

        return stri;
    }

    /** Returns the positive difference between the maximum element and minimum element of the given array.
     *  Assumes array is nonempty. */
    public static int findMinMax(int[] array) {
        // TODO: Fill in this function.
        int min=array[0];
        int max=array[0];
        int sub;
        for (int i:array){
            if (i>=max){
                max=i;
            }
            if (i<=min){
                min=i;
            }
        }
        sub=max-min;
        return sub;
    }

    /**
      * Uses recursion to compute the hailstone sequence as a list of integers starting from an input number n.
      * Hailstone sequence is described as:
      *    - Pick a positive integer n as the start
      *        - If n is even, divide n by 2
      *        - If n is odd, multiply n by 3 and add 1
      *    - Continue this process until n is 1
      */
    public static List<Integer> hailstone(int n) {
        return hailstoneHelper(n, new ArrayList<>());
    }

    private static List<Integer> hailstoneHelper(int x, List<Integer> list) {
        // TODO: Fill in this function.
        List<Integer> number=new ArrayList<>();
        number.add(x);
        while (x!=1){
        if (x%2==0){
            x=x/2;
            number.add(x);
        }else{
            x=x*3+1;
            number.add(x);
        }
        }
        return number;
    }

}
