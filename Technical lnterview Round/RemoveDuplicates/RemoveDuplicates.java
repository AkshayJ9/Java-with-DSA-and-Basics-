/*
The HashSet class from the java.util package is imported.
A HashSet is a collection that does not allow duplicate elements, making it ideal for tasks like removing duplicates from a dataset.

The class RemoveDuplicates contains the main method, which is the entry point of the program.


This is the starting point of the program.


A one-dimensional array arr is declared and initialized with a series of integers.
The array contains duplicate values (e.g., 6, 3, 9, 8, 7, etc.).


A HashSet named set is created.
This HashSet will store the integers from the array.
Since HashSet does not allow duplicate elements, adding duplicates to it will automatically remove them.


A for-each loop is used to iterate through each element in the array arr.
For each integer num in the array:
The program attempts to add num to the HashSet using the add() method.
If the integer is already present in the HashSet, it will not be added again (duplicates are ignored).
For example:
When 4 is encountered the first time, it is added to the HashSet.
When 4 is encountered again later, the HashSet ignores it since 4 is already present.


Finally, the program prints the contents of the HashSet.
The result will be a collection of unique integers from the input array.
Note: The order of elements in a HashSet is not guaranteed; the integers may appear in any order.


*/

import java.util.HashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = { 4, 6, 1, 2, 7, 6, 9, 3, 3, 9, 8, 8, 7, 4, 1, 5, 10 };
        HashSet<Integer> set = new HashSet<>();

        // it stores the integer from array
        for (int num : arr) {
            set.add(num);
        }
        System.out.println(set);

    }
}
