
package Arrays.Midium;
import java.util.*;
public class Longest_Consecutive_Sequence {
    public static void main(String[] args) {
        int arr[] ={102,4,100,1,3,2,104,103,1,1};
        int longest =1;
        int length =0;
        int max =Integer.MIN_VALUE;
        Set<Integer> set = new HashSet<>();
        //store all elements in set it also remove dublicates.
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        for (int i = 0; i < arr.length; i++) {
            length=0;
            if (set.contains(arr[i])) {
                
            
            if (!set.contains(arr[i]-1)) {
                int temp = arr[i];
                while (set.contains(temp)) {
                     length +=1;
                     temp++;
                }
            }
            }
            max  = Math.max(max, length);

        }
        System.out.println(max);

    }
}
