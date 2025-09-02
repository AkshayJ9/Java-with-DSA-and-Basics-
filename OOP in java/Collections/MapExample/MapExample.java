import java.util.Hashtable;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<String, Integer> students = new Hashtable<>();
        // Map<String, Integer> students = new HashMap<>();

        students.put("Akshay", 55);
        students.put("Navin", 85);
        students.put("Parag", 88);
        students.put("PanParag", 25);

        System.out.println(students);

        for (String key : students.keySet()) {
            System.out.println(key + ":" + students.get(key));
        }

    }
}