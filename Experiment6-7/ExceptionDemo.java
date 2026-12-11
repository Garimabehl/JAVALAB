
class AgeException extends Exception {
    AgeException(String message) {
        super(message);
    }
}

public class ExceptionDemo {
    static void checkAge(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("Age must be 18 or above!");
        } else {
            System.out.println("Eligible");
        }
    }

    public static void main(String[] args) {
        try {
            int a = 10, b = 0;
            System.out.println(a / b);

            checkAge(16);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch (AgeException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Finally block executed");
        }
    }
}
