import java.util.Scanner;

public class variables {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter the value of b: ");
        float b = sc.nextFloat();

        float sum = a + b;

        System.out.println("The sum: " + sum);

        sc.close();
    }
}