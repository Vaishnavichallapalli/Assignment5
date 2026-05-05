package Assignment5;
import java.util.Scanner;

public class UserNameGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter full name:");
        String fullName = sc.nextLine();
        fullName = fullName.trim();

        String[] nameParts = fullName.split(" ");

        String firstName = nameParts[0];
        String lastName = nameParts[nameParts.length - 1];

        String username = firstName + "." + lastName;

        username = username.toLowerCase();

        System.out.println("Generated Username: " + username);

        sc.close();
    }
}
