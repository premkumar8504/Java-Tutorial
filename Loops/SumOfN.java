package Loops;

import java.util.Scanner;

public class SumOfN {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int num = sc.nextInt();
            int sum = 0;
            int i = 1;

            while (i <= num) {
                sum += i;
                i++;
            }
            System.out.println("Sum is: " + sum);
        }
    }
}
