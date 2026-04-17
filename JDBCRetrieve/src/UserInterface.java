import java.util.List;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age");

        int age = sc.nextInt();

        FitFreakManagementSystem system = new FitFreakManagementSystem();
        List<FitFreak> list = system.retrieveFitFreakListBasedOnAge(age);

        if (list == null || list.isEmpty()) {
            System.out.println("No FitFreak records available for the given age");
        } else {
            for (FitFreak f : list) {
                System.out.println(f.toString());
            }
        }

        sc.close();
    }
}