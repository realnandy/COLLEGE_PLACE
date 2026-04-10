package JAVA.Problems;
import java.util.Scanner;

public class PasswordStrength {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        StringBuilder result = new StringBuilder();

        int score = 0;

        if(password.length() >= 8)
            score++;

        if(password.matches(".*[A-Z].*"))
            score++;

        if(password.matches(".*[a-z].*"))
            score++;

        if(password.matches(".*[0-9].*"))
            score++;

        if(password.matches(".*[@#$%^&*!].*"))
            score++;

        if(score <= 2)
            result.append("Weak Password");
        else if(score <= 4)
            result.append("Medium Password");
        else
            result.append("Strong Password");

        System.out.println("Password Strength: " + result);

        sc.close();
    }
}
