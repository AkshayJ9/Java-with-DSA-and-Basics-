
public class 3DArray {
    public static void main(String[] args) {
        
        int num[][][] = new int[3][4][5]; // this is 3D array 

        for(int i = 0;i<num.length;i++){
            for(int j = 0;j<num[i].length;j++){
                num[i][j] = (int)(Math.random() * 10);
            }
        }
        
        
        for(int n[] : num){
            for(int m : n){
                System.out.println( m + "");
            }
            System.out.println();
        }
    }
}
