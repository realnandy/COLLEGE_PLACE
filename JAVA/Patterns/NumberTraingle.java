
import java.util.Scanner;

public class NumberTraingle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();

        for (int i = 1; i <= rows; i++) {
            // Print leading spaces for alignment
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // Print numbers with a space
            for (int k = 1; k <= i; k++) {
                System.out.print(i + " ");
            }
            
            System.out.println();
        }
        scanner.close();
    }
}


