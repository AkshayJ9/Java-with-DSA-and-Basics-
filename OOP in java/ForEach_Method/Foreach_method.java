// package ForEach_Method/Foreach_method;

import java.util.Arrays;
import java.util.List;

public class Foreach_method {

    public static void main(String a[]) {

        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);

        // we will create a object here
        // Consumer<Integer> con = new Consumer<Integer>() {
        // public void accept(Integer n) {
        // System.out.println(n);

        // }

        // with lambda expression
        // Consumer<Integer> con = (n) -> System.out.println(n);
        // nums.forEach(con);

        // also we will use in that way of lambda expression
        nums.forEach(n -> System.out.println(n));

    };

}
// }
