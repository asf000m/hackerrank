import java.util.Scanner;

public class JavaLoopsII {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        int queries = in.nextInt();
        
        for (int i = 0; i < queries; i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
            
            int result = 0;
            
            for (int j = 0; j < n; j++) {
                
                if (j == 0) {
                    result = a + (int) Math.pow(2, 0) * b;
                }
                else {
                    result += (int) Math.pow(2, j) * b;
                }
                
                System.out.print(result);
                
                if (j < n - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
        
        in.close();
    }
}