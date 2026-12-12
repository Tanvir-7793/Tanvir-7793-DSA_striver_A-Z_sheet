package Arrays.Basic;

public class Remove_Dublicate_From_Array {
    public static void main(String[] args) {
        int [] arr = {1,1,2,2,2,3,3,4};

        int i=0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[j]!=arr[i]) {
                arr[i+1] = arr[j];
                i++;
            }
        }

        // Print unique elements
        for (int k = 0; k <= i; k++) {
            System.out.print(arr[k] + " ");
        }

        System.out.println();

        // Number of unique elements
        System.out.println("Unique count: " + (i + 1));
        int x=4;
         int sqt =(int) Math.sqrt(x);
        System.out.println(sqt);
        
    }
}
