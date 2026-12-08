package CollectionFramework;
import java.util.ArrayList;

public class LearnArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Adding elements to the ArrayList
        // Using add() method
        list.add(10);
        list.add(12);
        list.add(34);
        list.add(56);
        list.add(122);
        System.out.println(list);

        // Accessing elements from the ArrayList
        // Using get() method
        System.out.println(list.get(0));
        System.out.println(list.get(2));

        list.contains(56); // Returns true if the list contains the specified element
        System.out.println(list.contains(56));
        System.out.println(list.contains(100)); // Returns false

        // Removing elements from the ArrayList
        // Using remove() method
        list.remove(2); // Removes the element at index 2
        System.out.println(list);

        list.remove(Integer.valueOf(56)); // Removes the first occurrence of the specified element
        System.out.println(list);

        // Size of the ArrayList
        System.out.println("Size of the list: " + list.size());

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(1);   
        list2.add(2);
        list2.add(3);
        list2.add(56);

        System.out.println(list2);

        // Adding all elements of list2 to list
        // Using addAll() method
        list.addAll(list2);     
        System.out.println("After adding list2 to list: " + list);  

        // Clearing the ArrayList
        // Using clear() method
        list.clear(); // Removes all elements from the list
        System.out.println("After clearing, size of the list: " + list.size());

        // Checking if the ArrayList is empty
        // Using isEmpty() method
        System.out.println("Is the list empty? " + list.isEmpty());

        // For loop to iterate through the ArrayList
        for (int i = 0; i < list2.size(); i++) {
            System.out.println("Element at index " + i + ": " + list2.get(i));
        }   



        // FOR STRING ELEMENTS
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Hello");
        stringList.add("World");
        stringList.add("Java");
        System.out.println(stringList);

        // Accessing elements from the ArrayList
        System.out.println(stringList.get(0));
        System.out.println(stringList.get(2));

        // Removing elements from the ArrayList
        stringList.remove(1);
        System.out.println(stringList);

        // Size of the ArrayList
        System.out.println("Size of the string list: " + stringList.size());

        // Clearing the ArrayList
        stringList.clear();
        System.out.println("After clearing, size of the string list: " + stringList.size());

        // Checking if the ArrayList is empty
        System.out.println("Is the string list empty? " + stringList.isEmpty());

        // For loop to iterate through the ArrayList
        for (int i = 0; i < stringList.size(); i++) {
            System.out.println("Element at index " + i + ": " + stringList.get(i));
        }

    }
}
