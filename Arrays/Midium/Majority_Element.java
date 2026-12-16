package Arrays.Midium;

import java.util.Arrays;

// Question: Majori majority element where element greater than N/2 times.
// given an array of integers and we have to find out which element D appears more than N/2 times
public class Majority_Element {
    public static int brut_force(int array[], int max){
        for (int i = 0; i < array.length; i++) {
            int count =0;
            for (int j = 0; j < array.length; j++) {
                
                if (array[j]==array[i]) {
                    count++;
                }
                
                
            }
             if (count>max) {
                    return array[i];
                }
        }
        return -1;
    }
    public static int optimal(int array[], int max){
        // for detailed explanation refer notes
        int count =0;
        int element = array[0];
        for (int i = 0; i < array.length; i++) {
            
            if (count==0) {
                count = 1;
                element = array[i];
            }
            else if (array[i]==element) {
                count++;
            }
            
            else{
                count--;
            }
            
        }

        int count1=0;
        for (int i = 0; i < array.length; i++) {
            if (array[i]==element) {
                count1++;
            }
        }

        if (count1>max) {
            return element;
        }
        return -1;
    }
    public static void main(String[] args) {
       // int array[] = {2,2,3,3,1,2,2};
       int [] array ={7,7,5,7,5,1,5,7,5,5,7,7,5,5,5,5};
        int max = array.length / 2;
        //System.out.println(brut_force(array, max));
        System.out.println(optimal(array, max));
    }
}
