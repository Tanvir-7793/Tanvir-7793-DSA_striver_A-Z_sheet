package Arrays.Basic;

public class Best_Time_To_Buy_And_Sell_Stock {
    public static void main(String[] args) {
        int [] array = {7,1,5,3,6,4};
        int profit = 0;
        int min = array[0]; // asuume that first element is minimum.
        for (int i = 0; i < array.length; i++) {
            int cost = array[i] - min;
            profit = Math.max(profit, cost);
            min = Math.min(min, array[i]);
        }

        System.out.println(profit);
    }
}
