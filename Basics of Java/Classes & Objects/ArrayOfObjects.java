class Student {
    int rollNo;
    String name;
    int marks;

}

public class ArrayOfObjects {
    public static void main(String args[]) {

        Student s1 = new Student();
        s1.rollNo = 1;
        s1.marks = 85;
        s1.name = "Akshay";

        Student s2 = new Student();
        s2.rollNo = 4;
        s2.marks = 74;
        s2.name = "Abhishek";

        Student s3 = new Student();
        s3.rollNo = 9;
        s3.marks = 85;
        s3.name = "Parag";

        // System.out
        // .println("Roll NO :" + s1.rollNo + "\n" + " Marks : " + s1.marks + "\n" + "
        // Name : " + s1.name + ": ");

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        // Normal Loop

        // for (int i = 0; i < students.length; i++) {
        // System.out.println(
        // "RollNo : " + students[i].rollNo + "," + " Name : " + students[i].name + ","
        // + " Marks : "
        // + students[i].marks);
        // }

        // Enhanced For Loop (ForEach Loop)

        for (Student stud : students) {
            System.out.println(stud.rollNo + " : " + stud.name + " : " + stud.marks);
        }

        // int nums[] = new int[4];
        // nums[0] = 4;
        // nums[1] = 7;
        // nums[2] = 9;
        // nums[3] = 5;

        // for (int i = 0; i < nums.length; i++) {

        // System.out.println(nums[i]);
        // }
    }
}
