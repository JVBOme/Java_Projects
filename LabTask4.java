import java.util.Scanner;
import Pack.MyClass;
import java.util.InputMismatchException;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                MyClass.displayMenu(scanner);
            } catch (InputMismatchException error) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}
