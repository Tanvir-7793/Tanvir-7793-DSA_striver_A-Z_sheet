public class Patterns {
    void Pattern1(){
        int n= 3;
        for(int i =1; i<=n;i++){
        for(int j=1; j<=n+1;j++){
            System.out.print("*");
        }
        System.out.println();
    }
    }
    /*
    void Pattern2(){
        int n= 4;
        for(int i=0;i<n;i++){
            for(int j=0;j< (n-i);j++){
                System.err.print("*");
            }
            System.err.println();
        }
    }
    void Pattern3(){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < (3-i-1); j++) {
                System.err.print(" ");
            }
            for (int k = 0; k < (2*i+1); k++) {
                System.err.print(" "+(k+1));
            }
            for (int j = 0; j < (3-i-1); j++) {
                System.err.print(" ");
            }
            System.out.println();
        }
    }
    void Pattern4(){
        for (int i = 0; i < 5; i++) {
            for (int j = 5; j >(i+1) ; j--) {
                System.out.print(" ");
            }
            for (int j = 0; j < (2*i+1); j++) {
                System.out.print("*");
            }
            for (int j = 5; j >(i+1) ; j--) {
                System.out.print(" ");
            }
            System.out.println();
            
        }
    }
    void Pattern5(){
        int n=5;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
                
            }
            for (int j = 0; j < ((2*n)-(2*i+1)); j++) {
                System.out.print("*");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
                
            }
            System.out.println();
            
        }
    }
    void Pattern6(){
        

        for (int i = 0; i < 4; i++) {
            for (int j = 4; j >(i+1) ; j--) {
                System.out.print(" ");
                
            }
            for (int j = 0; j < (2*i+1); j++) {
                System.out.print("*");
            }
            for (int j = 4; j >(i+1) ; j--) {
                System.out.print(" ");
                
            }
            System.out.println();
            
        }
        

        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < (i+1); j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < ((2*3)-(2*i+1)); j++) {
                System.out.print("*");
                
            }
            for (int j = 0; j < (i+1); j++) {
                System.out.print(" ");
            }
            System.out.println();
            
        }
    }
    void Pattern7(){
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < (i+1); j++) {
                System.out.print("*");
                
            }
            for (int j = 4; j < (i+1) ; j--) {
                System.out.print(" ");
                
            }
            System.out.println();
            
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 3; j > i; j--) {
                System.out.print("*");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }

    }
    void Pattern8(){

    // Question: 
    //     1
    //     0 1
    //     1 0 1
    //     0 1 0 1
    //     1 0 1 0 1
         

        int n=5;
        int start;
        //Outer Loop
        for (int i = 0; i < n; i++) {

            // If no row no is even then start = 1
            if (i % 2 == 0) {
                start = 1;
            }
            else{
                start = 0;
            }

            // loop for printing traingle Coumn (0,1)
            for (int j = 0; j < (i+1); j++) {
                System.out.print(" "+start);
                start = 1- start;
            }

            System.out.println();


        }
    }
    void Pattern9(){

        //Question 
        //  1      1
        //  12    21
        //  123  321
        //  12344321
       
        int n= 4;
        //This is Strivers Method
        int space = 2 * (n-1);

        for (int i = 0; i < n; i++) {
            // For Numbers
            for (int j = 1; j <= (i+1) ; j++) {
                System.out.print(j);
            }

            //For Spacing
             for (int j = 1; j <= ((2*n)-(2*i+2)); j++) {
                System.out.print(" ");
                
             }

            // for (int j = 1; j <= space; j++) {
            //     System.out.print(" ");
                
            // }

             // for Numbers
            for (int j = (i+1); j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
            space = space -2;
        }
    }
    void Pattern10(){
        // 1
        // 2 3
        // 4 5 6
        // 7 8 9 10
        // 11 12 13 14 15

        int n=5;
        int start = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (i+1); j++) {
                System.out.print(" "+start);
                start = start +1;
            }
            System.out.println();
        }
    }
    void Pattern11(){
        int n = 5;
        //Printing for 1st pattern
        for (int i = 0; i < n; i++) {
            //For Spacing
            for (int j = 0; j < (n-i-1); j++) {
                System.out.print(" ");
            }
            //for star
            for (int j = 0; j <(i+1); j++) {
                System.out.print("*");
                
            }
            System.out.println();
            
        }

        //Printing for 2nd pattern
        for (int i = 0; i < n; i++) {
            //For Spacing
            for (int j = n; j > (n-i-1); j--) {
                System.out.print(" ");
            }

            //for star
            for (int j = n; j >(i+1); j--) {
                System.out.print("*");
                
            }
            System.out.println();
            
        }
    }
 */

   

    public static void main(String[] args) {
        Patterns p = new Patterns();
        p.Pattern1();
        
        
        
    }
    
}
