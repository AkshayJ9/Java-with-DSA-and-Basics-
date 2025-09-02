public class Five {
    public static void main(String arg[]){


        byte b = 125;
        int a = b;
        System.out.println(a);
        
        // we are doing TypeCasting here
        int c = 289;
        // int c = 23;
        byte k = (byte)c; // its convert the into bytes
        System.out.println(k);
    
        float f = 5.6f;
        int t = (int) f;
        System.out.println(t);


        // TypePromoting

        byte x = 10;
        byte y = 2;
        int z =  x * y;
        System.out.println(z);

    }
}
