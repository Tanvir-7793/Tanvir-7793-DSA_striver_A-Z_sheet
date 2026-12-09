package Hashing.BasicsOfHashing;
// Notes avilables in Hashing_in_DSA_Java_Notes.md
import java.util.HashMap;

public class HashMap_In_Java {
    
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Rahul");
        map.put(102, "Amit");
        map.put(103, "Tanvir");
        map.put(104, "Akash");

        System.out.println(map.get(103));
    }
}
