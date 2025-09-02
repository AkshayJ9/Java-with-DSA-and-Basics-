
import java.lang.reflect.Array;
import java.util.List;
import java.util.Arrays;

public class Streamapi {

    public static void main(String args[]) {

        List<Integer> nums = Arrays.asList(4, 5, 7, 6, 2);

        // // normal for loop

        // for (int i = 0; i < nums.size(); i++) {
        // System.out.println(nums.get(i));
        // }

        // // enhance for loop
        // for (int n : nums) {
        // System.out.println(n);
        // }

        // for each loop
        nums.forEach(n -> System.out.println(n));

        // int sum = 0;
        // for (int n : nums) {

        // if (n % 2 == 0) {

        // n = n * 2;
        // sum = sum + n;
        // }
        // }
        // System.out.println(sum);

    }
}