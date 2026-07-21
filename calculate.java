public class calculate {

    public static void add(float a, float b) {
        float sum = a + b;
        System.out.printf("Addition = %.2f\n", sum);
    }

    public static void subtract(float a, float b) {
        float difference = a - b;
        System.out.printf("Subtraction = %.2f\n", difference);
    }

    public static void multiply(float a, float b) {
        float product = a * b;
        System.out.printf("Multiplication = %.2f\n ", product);
    }

    public static void divide(float a, float b) {
        float quotient = a / b;
        System.out.printf("Division = %.2f\n", quotient);
    }
    public static void main(String[] args) {

        float a = 40;
        float b = 20;

        add(a, b);
        subtract(a, b);
        multiply(a, b);
        divide(a, b);
    }
}