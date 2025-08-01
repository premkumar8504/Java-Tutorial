package Problems;

import java.util.Scanner;

public class EvenOddSum {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int evenSum = 0;
            int oddSum = 0;
            System.out.println("Enter integers (type 0 to stop):");
            while (true) {
                int num = sc.nextInt();

                if (num == 0) {
                    break; // Stop input when user enters 0
                }

                if (num % 2 == 0) {
                    evenSum += num;
                } else {
                    oddSum += num;
                }
            }
            System.out.println("Sum of even integers: " + evenSum);
            System.out.println("Sum of odd integers: " + oddSum);
            // good practice to close Scanner
        }
    }
}
