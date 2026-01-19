import java.util.Scanner;

public class SubstringExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter user name: ");
        String username = sc.nextLine();

        System.out.print("Enter number of characters to display: ");
        int n = sc.nextInt();

        // Extract first n characters
        String result = username.substring(0, n);

        System.out.println("Displayed name: " + result);
    }
}
