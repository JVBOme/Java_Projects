package Pack;

import java.util.Scanner;

public class MyClass {
 public static double CeltoFar(double x) {
  return (x * 1.8) + 32;
 }
 public static boolean IsEven(int x) {
  if (x % 2 == 0) {
   return true;
  } else {
   return false;
  }
 }
 public static double InchestoCmConvert(double x) {
  return x * 2.54;
 }
 public static int RectangleArea(int x, int y) {
  return x * y;
 }
 public static int addRangeOfNumbers(int x, int y) {
  int sum = 0;
  for (int i = x; i <= y; i++) {
   sum += i;
  }
  return sum;
 }
public static void TryAgain(Scanner scanner) {
    System.out.println("Try Again? Y/N");
    String tryAgain = scanner.next();
    if (tryAgain.equalsIgnoreCase("Y")) {
            MyClass.displayMenu(scanner);
        } else {
            System.out.println("Exiting the program.");
            System.exit(0);
        }
    }
public static void displayMenu(Scanner scanner) {
        System.out.println("--------------------------------");
        System.out.println("          MENU OPTIONS          ");
        System.out.println("--------------------------------");
        System.out.println("[1] Celsius to Fahrenheit");
        System.out.println("[2] Check if a number is even");
        System.out.println("[3] Convert inches to centimeters");
        System.out.println("[4] Calculate rectangle area");
        System.out.println("[5] Add numbers in a range");
        System.out.println("");
        System.out.print("Enter your choice (1-5): ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter temperature in Celsius: ");
                double celsius = scanner.nextDouble();
                double fahrenheit = Pack.MyClass.CeltoFar(celsius);
                System.out.println(celsius + "°C is equal to " + fahrenheit + "°F");
                break;
            case 2:
                System.out.print("Enter a number: ");
                int number = scanner.nextInt();
                boolean isEven = Pack.MyClass.IsEven(number);
                if (isEven) {
                    System.out.println(number + " is even.");
                } else {
                    System.out.println(number + " is odd.");
                }
                break;
            case 3:
                System.out.print("Enter length in inches: ");
                double inches = scanner.nextDouble();
                double centimeters = Pack.MyClass.InchestoCmConvert(inches);
                System.out.println(inches + " inches is equal to " + centimeters + " centimeters.");
                break;
            case 4:
                System.out.print("Enter length of rectangle: ");
                int length = scanner.nextInt();
                System.out.print("Enter width of rectangle: ");
                int width = scanner.nextInt();
                int area = Pack.MyClass.RectangleArea(length, width);
                System.out.println("Area of rectangle: " + area);
                break;
            case 5:
                System.out.print("Enter starting number: ");
                int start = scanner.nextInt();
                System.out.print("Enter ending number: ");
                int end = scanner.nextInt();
                int sum = Pack.MyClass.addRangeOfNumbers(start, end);
                System.out.println("Sum of numbers from " + start + " to " + end + " is: " + sum);
                break;
            default:
                System.out.println("Invalid choice. Please select a number between 1 and 5.");
        }
    }
}
