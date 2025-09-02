/*
Set (Interface) → A collection that does not allow duplicates and can be unordered or ordered depending on implementation.
    - Set is an interface which extends Collection interface.

    - Set is implemented by HashSet, LinkedHashSet, and TreeSet.
    - Set has no duplicate elements.


    - HashSet (Class) → An unordered collection that does not allow duplicates.
    - LinkedHashSet (Class) →  Maintains insertion order, slightly slower than HashSet, allows one null value.
    - TreeSet (Class) → An ordered collection that does not allow duplicates. and makes it in ascending order.or sorted order.



*/

import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.LinkedHashSet;

public class SetExample {
    public static void main(String[] args) {

        // Set<Integer> nums = new HashSet<Integer>();
        // Set<Integer> nums = new TreeSet<Integer>();
        Set<Integer> nums = new LinkedHashSet<Integer>();
        nums.add(62);
        nums.add(84);
        nums.add(52);
        nums.add(21);
        nums.add(21);

        for (int n : nums) {
            System.out.println(n);
        }
    }
}
