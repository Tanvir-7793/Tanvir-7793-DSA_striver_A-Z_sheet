public class Check_String_Palandrom_OR_NOT {
    static  boolean Check_String_Palandrom(String str,int l){
        char[] arr = str.toCharArray();

        if (l>= str.length()/2) {
            return true;
        }
        if (arr[l]!= arr[str.length()-l-1]) {
            return false;
        }
        //swap(str, l, r);
        return Check_String_Palandrom(str, l+1);
        
    }
    
    public static void main(String[] args) {
        String str = "MADAM";
       System.out.println( Check_String_Palandrom(str, 0));
        
    }
}
