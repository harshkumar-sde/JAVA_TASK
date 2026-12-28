
import java.util.Scanner;

public class program17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long num = sc.nextLong();

        int count = 0;
        long temp = num;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp = temp / 10;
            }
        }

        System.out.println("Total digits in " + num + " = " + count);
        sc.close();
    }
}
