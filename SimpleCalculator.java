public class SimpleCalculator{
    public static void Operations(int a, int b){ 
        int sum = a + b;
        System.out.println("Sum: " + sum);
        int difference = a - b;
        System.out.println("Difference: " + difference);
        int product = a * b;
        System.out.println("Product: " + product);
        if (b == 0) {
            System.out.println("Quotient: Division by zero is not allowed.");
        } else {
        
            double quotient = (double) a / b;
            System.out.println("Quotient: " + quotient);
        }
    }
    public static void main(String[] args) {
        System.out.println("calculate this value");
        Operations(10, 5);   
    }
}
