package Hashing.BasicsOfHashing;
// Notes avilables in Hashing_in_DSA_Java_Notes.md
import java.util.HashSet;

public class HashSet_In_Java {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate: not added again
        set.add(23);

        System.out.println(set);
    }
}
