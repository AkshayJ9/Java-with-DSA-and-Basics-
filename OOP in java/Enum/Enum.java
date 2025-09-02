
enum Status {
    Running, Failed, Pending, Success;
}

public class Enum {
    public static void main(String[] args) {
        System.out.println("This is the Enum...");

        // This step is shown the only one status
        // Status ss = Status.Failed;
        // System.out.println(ss.ordinal() + ":" + ss);

        // This step is shown the all the status
        Status[] ss = Status.values();

        for (Status s : ss) {
            System.out.println(s.ordinal() + ":" + s);
        }

    }
}
