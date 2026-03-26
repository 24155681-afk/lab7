public class ArithmeticExceptionDemo2 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0; // will cause exception

        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught by try-catch-finally block");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}