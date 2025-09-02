/*
Used when we want multiple sorting criteria without modifying the class.
Implements the compare() method.
Used when we cannot modify the class or need different sorting orders.

*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student {
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

}

public class EXComparator {
    public static void main(String args[]) {
        Comparator<Student> com = new Comparator<Student>() {
            public int compare(Student i, Student j) {
                if (i.age > j.age) {
                    return 1;
                } else {
                    return -1;
                }
            }
        };

        List<Student> stud = new ArrayList<>(); // Explicit type for Java < 7
        stud.add(new Student(20, "Akshay"));
        stud.add(new Student(23, "Sudarshan"));
        stud.add(new Student(25, "Mahesh"));
        stud.add(new Student(21, "Parag"));

        Collections.sort(stud, com); // Correct method call

        // for the correcr ordering we will use the enhance for loop

        for (Student s : stud) {

            System.out.println(s);
        }
    }

}
