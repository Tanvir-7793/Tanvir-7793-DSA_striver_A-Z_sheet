package Arrays.Basic;
import java.util.Arrays;
import java.util.HashMap;

// imp
public class Two_Sum {

     public static  int[] better_approach(int[] nums, int target) {
        HashMap <Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length;i++){
            int req = target - nums[i];
            if(map.containsKey(req)){
                return new int[] {map.get(req), i};
            }
            else{
                map.put(nums[i],i);
            }
        }
      return new int[] {};
    }

    public static int [] brut_force_approach(int [] nums, int target){

        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (i==j) {
                    continue;
                }
                else if (nums[i]+ nums[j] == target) {
                    return new int[]{i,j};
                }
            }
        }

        return new  int[] {};

        // TC - O(n^2)
        // SC - O(1) 
    }
    public static void main(String[] args) {
        int arr [] ={2,6,5,8,11};
        int target = 14;
       //System.out.println(Arrays.toString(better_approach(arr, target)));
       //System.out.println(Arrays.toString(brut_force_approach(arr, target)));
    }
}
