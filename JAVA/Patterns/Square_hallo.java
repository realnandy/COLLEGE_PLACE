
public class Square_hallo {
    public static void main(String[] args) {
        System.out.println("SQUARE HALLOW PATTERN:");
        int size = 5; // Size of the square

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == 0 || i == size - 1 || j == 0 || j == size - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    
}
