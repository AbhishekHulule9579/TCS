package demo1;

public class FibonacciSeries {

    public static void printFibonacci(int n) {
        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }

    public static void main(String[] args) {
        int terms = 10; // You can change this value
        printFibonacci(terms);
    }
}
