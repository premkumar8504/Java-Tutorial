package Loops;

import java.util.Scanner;

public class OneToN {

    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        try (Scanner sc = new Scanner(System.in)) {
            int num = sc.nextInt();
            int i = 1;

            while (i <= num) {
                System.out.print(i + " ");
                i++;
            }
            System.out.println();
        }
    }
}
