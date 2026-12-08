public class ReverseAnArrayBy_Recursion {

    static  void ReverseAnArray(int [] array,int l, int r){
        if (l>=r) {
            return;
        }
        swap(array, l, r);
        ReverseAnArray(array, l+1, r-1);
        
    }
    public static void swap(int[] arr, int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}
    public static void main(String[] args) {
        int array[] = {1,4,8,4,5,5,2,19};
        int r = array.length-1;
        ReverseAnArray(array,0,r);
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
