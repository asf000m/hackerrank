import java.util.Scanner;

public class JavaEndOfFile {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int counter = 1;
        while (sc.hasNext() != false) {
            String line = sc.nextLine();
            System.out.println(counter + " " + line);
            counter++;
        }
        
        sc.close();
    }
}
