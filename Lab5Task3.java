import java.util.Scanner;

public class Lab5Task3	 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers (N): ");
        int N = sc.nextInt();  

        int count = 0; 

        System.out.println("Enter " + N + " integers:");
        for (int i = 0; i < N; i++) {
            int num = sc.nextInt();
            if (num == 0) {
                count++; 
            }
        }

        System.out.println("Number of zeros: " + count);
    }
}
