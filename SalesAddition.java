import java.util.Scanner;

public class SalesAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] branch1 = new int[3];
        int[] branch2 = new int[3];
        int[] totalSales = new int[3];

        System.out.println("Enter sales of Branch 1 (3 months):");
        for (int i = 0; i < 3; i++) {
            branch1[i] = sc.nextInt();
        }

        System.out.println("Enter sales of Branch 2 (3 months):");
        for (int i = 0; i < 3; i++) {
            branch2[i] = sc.nextInt();
        }

        // Adding both branch sales
        for (int i = 0; i < 3; i++) {
            totalSales[i] = branch1[i] + branch2[i];
        }

        System.out.println("Total Sales (Month-wise):");
        for (int i = 0; i < 3; i++) {
            System.out.println("Month " + (i + 1) + ": " + totalSales[i]);
        }
    }
}
