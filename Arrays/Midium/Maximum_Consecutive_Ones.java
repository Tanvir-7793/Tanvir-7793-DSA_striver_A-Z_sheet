package Arrays.Midium;

public class Maximum_Consecutive_Ones {
    public static void main(String[] args) {
        int [] array = {1,1,0,0,1,1,1,0,0,1};
        int count =0;
        int max = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 1) {
                count ++;
            }
            else if (array[i]==0) {
                count = 0;
            }

            if (count> max && count != 1) {
                max = count;
            }
            
        }
        System.out.println(max);
    }
}
