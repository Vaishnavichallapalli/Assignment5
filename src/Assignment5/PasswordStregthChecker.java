package Assignment5;
import java.util.Scanner;
public class PasswordStregthChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter password:");
        String password = sc.nextLine();

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecialChar = false;

        if (password.length() >= 8) {
            for (int i = 0; i < password.length(); i++) {
                char ch = password.charAt(i);

                if (Character.isUpperCase(ch)) {
                    hasUppercase = true;
                } else if (Character.isLowerCase(ch)) {
                    hasLowercase = true;
                } else if (Character.isDigit(ch)) {
                    hasDigit = true;
                } else {
                    hasSpecialChar = true;
                }
            }

            if (hasUppercase && hasLowercase && hasDigit && hasSpecialChar) {
                System.out.println("Strong Password");
            } else {
                System.out.println("Weak Password");
            }

        } else {
            System.out.println("Password must be at least 8 characters");
        }

        sc.close();
    }
}

 
