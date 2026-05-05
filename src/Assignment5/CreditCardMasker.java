package Assignment5;
import java.util.Scanner;
public class CreditCardMasker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter credit card number:");
        String cardNumber = sc.nextLine();
        
        if (cardNumber.length() >= 4) {

            String lastFourDigits = cardNumber.substring(cardNumber.length() - 4);

            String maskedCard = "****-****-****-" + lastFourDigits;

            System.out.println("Masked Card Number: " + maskedCard);

        } 
        else {
            System.out.println("Invalid Card Number");
        }

        sc.close();
    }
}
