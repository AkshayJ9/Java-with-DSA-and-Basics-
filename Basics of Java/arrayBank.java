public class arrayBank {
    class array {

        public static void main(String args[]) {
            int[] phone = new int[3];
            phone[0] = 1234567890;
            phone[1] = 1234567891;
            phone[2] = 1234567892;

            int count = 1;
            for (int i = 0; i < phone.length; i++) {
                System.out.println("Phone number " + count + " is " + phone[i]);
                count++;
            }
        }
    }
}
