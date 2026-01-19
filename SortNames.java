import java.util.Arrays;

public class SortNames {
    public static void main(String[] args) {

        String[] students = {"Ravi", "Anitha", "Karthik", "Bala"};

        // Sorting names alphabetically
        Arrays.sort(students);

        System.out.println("Sorted Student Names:");
        for (String name : students) {
            System.out.println(name);
        }
    }
}
