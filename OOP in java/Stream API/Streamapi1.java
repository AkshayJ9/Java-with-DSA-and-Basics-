import java.util.Arrays;
import java.util.List;

public class Streamapi1 {
    public static void main(String args[]) {

        List<Integer> nums = Arrays.asList(4, 6, 2, 3, 8, 9);

        // Processing directly in a single stream
        int result = nums.stream()
                .filter(n -> n % 2 == 0) // Get even numbers
                .map(n -> n * 2) // Multiply by 2
                .reduce(0, (c, e) -> c + e); // Sum all

        System.out.println("Sum of even numbers doubled: " + result);

        // Creating a new stream for forEach() (Streams cannot be reused)
        nums.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .forEach(n -> System.out.println("Processed Number: " + n));
    }
}
