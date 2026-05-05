package Assignment5;
import java.util.Scanner;
public class URLShortner {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter title:");
        String title = sc.nextLine();

        title = title.toLowerCase();
        title = title.replaceAll("[^a-z0-9 ]", "");
        String slug = title.replace(" ", "-");
        System.out.println("Generated URL Slug:");
        System.out.println(slug);
        sc.close();
    }
}


