public class Calc {

    public static void main(String[] args) {
        System.out.println("Welcome to the Omel Occeus Calculator 9000!");

        Scanner scanner = new Scanner(System.in);

         {
            System.out.print("Enter the first number: ");
            double x = scanner.nextDouble();

            System.out.print("Enter the second number: ");
            double y = scanner.nextDouble();

            System.out.println("Calculating...");

            System.out.println("Addition: " + x + " + " + y + " = " + (x + y));
            System.out.println("Subtraction: " + x + " - " + y + " = " + (x - y));
            System.out.println("Multiplication: " + x + " * " + y + " = " + (x * y));

            if (y != 0) {
                System.out.println("Division: " + x + " / " + y + " = " + (x / y));
                System.out.println("Modulus: " + x + " % " + y + " = " + (x % y));
            } else {
                System.out.println("Division:Cannot divide by zero.");
                System.out.println("Modulus:Cannot perform modulus by zero.");
            }

            System.out.println("Square of " + x + " = " + (x * x));
            System.out.println("Square of " + y + " = " + (y * y));

            
            double result = x + y * y + x;
            System.out.println("Custom Formula (x + y * y + x): " + x + " + " + y + " * " + y + " + " + x + " = " + result);

            System.out.println("Exiting the program. Goodbye!");

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values only.");
        } finally {
            scanner.close();
        }
    }
}
