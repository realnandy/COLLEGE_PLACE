
import java.util.Scanner;
 public class invertedStar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        for (int i = rows; i > 0; i--) {
            for (int j = i ; j > 0; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
    

