import java.util.Scanner;

import java.util.Scanner;
public class Lab5Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Lab Task 1 - Choose an option:");
        System.out.println("1. Print numbers from A to B (A ≤ B)");
        System.out.println("2. Print numbers from A to B (ascending or descending)");
        System.out.println("3. Sum of N numbers");
        System.out.println("4. Sum of cubes from 1 to N");
        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter A (start): ");
                int A1 = sc.nextInt();
                System.out.print("Enter B (end): ");
                int B1 = sc.nextInt();
                for (int i = A1; i <= B1; i++) {
                    System.out.println(i);
                }
                break;

            case 2:
                System.out.print("Enter A: ");
                int A2 = sc.nextInt();
                System.out.print("Enter B: ");
                int B2 = sc.nextInt();
                if (A2 < B2) {
                    for (int i = A2; i <= B2; i++) {
                        System.out.println(i);
                    }
                } else {
                    for (int i = A2; i >= B2; i--) {
                        System.out.println(i);
                    } }
                break;

            case 3:
                System.out.print("Enter number of values (N): ");
                int N3 = sc.nextInt();
                int sum = 0;
                System.out.println("Enter " + N3 + " numbers:");
                for (int i = 0; i < N3; i++) {
                    int num = sc.nextInt();
                    sum += num;
                }
                System.out.println("Sum = " + sum);
                break;

            case 4:
                System.out.print("Enter N: ");
                int N4 = sc.nextInt();
                int cubeSum = 0;
                for (int i = 1; i <= N4; i++) {
                    cubeSum += i * i * i;
                }
                System.out.println("Sum of cubes = " + cubeSum);
                break;

            default:
                System.out.println("Invalid choice. Please run the program again.");
        }

        sc.close();
    }}	
        