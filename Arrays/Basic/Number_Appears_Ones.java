package Arrays.Basic;
/*
Que - Find the number that appears one's and other number twice.
arr [] = {1,1,2,3,3,4,4}
ans = 2;
*/
public class Number_Appears_Ones {
    public static void brut_force_method(int []array){
        // By linear Search -
        int num =0;
        int count =0;
        for (int i = 0; i < array.length; i++) {
            num = array[i];
             count = 0; // Reset for every element
            for (int j = 0; j < array.length; j++) {
                if (num==array[j]) {
                    count ++;
                }
            }
            if (count ==1 ) {
               System.out.println(array[i]);
            }

        }
        // Time Complexity = O(n*2)
        //Space complexity = O(1)
    }

    public static void optimal_approach(int []array){
        //BY USING HASHING

        // for getting the size of hash array we neet to get total no in array.
        //thats why find the max element in the array.
        int max= array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i]>max) {
                max = array[i];
            }
        }

        // hash with size max+1 because 0 is extra.
        int [] hash = new int[max+1];
        for (int i = 0; i < hash.length; i++) {
            hash[array[i]] = hash[array[i]] +1;
            
        }
         int ans = hash[0]; // assume thate first element of hash is max
        for (int i = 0; i < hash.length; i++) {
            if (hash[i]==1) {
                System.out.println(i);
                
            }
         
        }
        

    // Time Complexity = O(n)
    //space complexity = O(n)
    }
    public static void main(String[] args) {
        int arr [] = {1,1,2,3,3,4,4};
       // brut_force_method(arr);
       optimal_approach(arr);

        

    }
}
