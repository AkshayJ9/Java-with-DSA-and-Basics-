public class Buffers {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Akshay ");
        sb.append(" Kakasaheb ");

        sb.insert(0, " Jadhav ");
        sb.setLength(30);
        sb.ensureCapacity(100);
        sb.delete(4, 5);
        sb.replace(9, 15, " Welcome ");
        // sb.hashCode();
        System.out.println(sb);
    }
}

// String Buffer : it is thread safe
// String Builder : it is not thread safe , in static builder their is a same
// methods as string buffer