package Arrays.Midium;
//Que - Find the largest sum of subarray 
// arr [] = [-2,-3,4,-1,-2,1,5,-3]   ans = 7 [4,-1,-2,1,5]
public class Maximum_Subarray_Sum {
    public static  int brut_force(int array[]){
        int max=0;
        for (int i = 0; i < array.length; i++) {
            
            for (int j = i; j < array.length; j++) {
                int sum =0;
                
                for (int k = i; k <= j; k++) {
                    // part of subarray
                    sum = sum + array[k];
                }
                max = Math.max(max, sum);
            }
        }
        return max;
    }
    public static int better_approach(int [] array){
        int max=0;
        for (int i = 0; i < array.length; i++) {
            int sum =0;
            for (int j = i; j < array.length; j++) {
                
                sum = sum + array[j];
                
                max = Math.max(max, sum);
            }
        }
        return max;
    }
    
    public static int optimal(int [] array){
        // Kadaners Algo
        int sum =0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
           

            max = Math.max(max, sum);
             if (sum<0) {
                sum =0;
            }
        }
        // if (max<0) {
        //     max=0;
        // }
        return max;
    }
    public static void main(String[] args) {
        //int array [] = {-2,-3,4,-1,-2,2,5,-3};
        int [] array ={-1};
        System.out.println(brut_force(array));
        System.out.println(better_approach(array));
        System.out.println(optimal(array));
    }
}
