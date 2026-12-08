import java.util.Scanner;;
public class Revision_pattterns {
    void pattern1(int n){
        /*
        for(int i=0;i<n;i++){
            for(int j=n;j>i;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
             */

        /*

        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for (int j = 0; j < i+1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
         */

        // for 4 to 1 [4,3,2,1,0]

        /*
        for (int i = 1; i <n; i++) {
            for (int j = 1; j < n-i; j++) {
                System.out.print("_");
            }
            // odd numbers [1,3,5,7,9]
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("*");
                
            }
            // for 4 to 1 [4,3,2,1,0]
            for (int j = 1; j < n-i; j++) {
                System.out.print("_");
            }
            System.out.println();   
        }
         */

        /*
    *
   ***
  *****
 *******
*********
 *******
  *****
   ***
    *
        */
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < (n-i); j++) {
                System.out.print("_");
            }
            for (int j = 0; j < 2*i-1; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < (n-i); j++) {
                System.out.print("_");
            }
           System.out.println();
        }
        
        for (int i = 1; i <= n; i++) {
             // reverse patter  of above pattern 
            for (int j = 0; j < i; j++) {
                System.out.print("_");
            }
            for (int j = 0; j <= 2*n-(2*i+1); j++) {
                System.out.print("*");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("_");
            }
            System.out.println();
        }
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        Revision_pattterns rp = new Revision_pattterns();
         rp.pattern1(n);
    }
    
}
