import java.util.ArrayList;
import java.util.List;

public class ArrayListeX {
    public static void main(String args[]) {

        // Creating an ArrayList of Integers and adding elements to it using add()
        // method of List interface

        // Collection nums = new ArrayList();

        List<Integer> nums = new ArrayList<Integer>();

        nums.add(1);
        nums.add(6);
        nums.add(9);
        nums.add(4);
        nums.add(7);
        nums.add(5);

        // Displaying the elements of the ArrayList using get() method of List interface
        System.out.println(nums.get(2));

        for (Object n : nums) {
            int num = (Integer) n;
            System.out.println(num * 2);
        }

        // System.out.println(nums);
    }
}
