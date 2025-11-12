import java.util.Scanner;

public class Lab5Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Sequence of integers ending with zero: ");
        int x = sc.nextInt();

        if (x == 0) {
            System.out.println(0);
            sc.close();
            return;
        }

        int max = x; // store the largest number
        while (true) {
            x = sc.nextInt();
            if (x == 0) break;   // end of sequence
            if (x > max) max = x;
        }

        System.out.println(max);
        sc.close();
    }
}
