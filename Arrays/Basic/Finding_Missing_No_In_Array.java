package Arrays.Basic;

public class Finding_Missing_No_In_Array {
    public static int better_approach(int [] array, int n){
         int []hash = new int[n+1]; 

        // hashing 
        for (int i = 0; i < array.length; i++) {
            hash[array[i]] = 1;
        }

        //Check if any no. has zero in hash array then print its index. because that index means missing element from array.
        for (int i = 1; i < hash.length; i++) {
            if (hash[i]==0) {
                return i;
            }
        }
        return -1;
        // Time complexity = O(n)+O(n)
        // Space complexity = O(n)
    }
    public static int optimal_approach(int [] array){
        //BY USING SUM.

        int n = array.length +1;
        int sum = (n *(n+1)) / 2; // actual sum from 1 to N;

        int sum2 =0;
         for (int i = 0; i < array.length; i++) {
            sum2 = sum2 + array[i];
         }

         int missing_no = sum - sum2;
         return missing_no;

         // Time Complexity = O(n)  and Space Complexity = O(1);
    }
    public static int optimal_approach2(int [] array){
        //BY USING XOR

        int xor1 = 0;
        int xor2 = 0;
        int n = array.length +1;
        // XOR all numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            xor1 = xor1 ^ i;
        }

        // XOR all array elements
        for (int i = 0; i < array.length; i++) {
            xor2 = xor2 ^ array[i];
        }

        return xor1 ^ xor2;
}

    public static void main(String[] args) {
        int [] array ={1,2,4,5};
        //int n = array.length+1; // becuase one no is missing.
       //System.out.println(better_approach(array,n));
       System.out.println(optimal_approach2(array));


    }
}