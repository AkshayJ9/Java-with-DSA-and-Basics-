
/*
Used when an object knows how to compare itself with another object.
Implements the compareTo() method.
Modifies the original class.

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

public class EXComparable {
    public static void main(String args[]) {

        // We can use here Lampbda Expression with Turnary Operator
        Comparator<Student> com = (i, j) -> i.age > j.age ? 1 : -1;

        List<Student> stud = new ArrayList<>(); // Explicit type for Java < 7
        stud.add(new Student(20, "Akshay"));
        stud.add(new Student(23, "Sudarshan"));
        stud.add(new Student(25, "Mahesh"));
        stud.add(new Student(21, "Parag"));

        Collections.sort(stud, com); // Correct method call

        // for loop the for ordering we will use the enhance for loop

        for (Student s : stud) {

            System.out.println(s);
        }
    }

}
