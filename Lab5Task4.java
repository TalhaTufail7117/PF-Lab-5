import java.util.Scanner;

public class Lab5Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0;
        System.out.println("Enter a sequence of non-negative integers (end with 0):");

        while (true) {
            int num = sc.nextInt();
            if (num == 0) {
                break;
            }
            count++; 
        }

        System.out.println("Length of the sequence: " + count);
    }
}
