
import java.util.Scanner;

class ATM{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 2710;

        System.out.print("Enter your ATM PIN: ");
        int pin = sc.nextInt();

        if (pin == correctPin) {
            System.out.println("PIN verified successfully.");
        } else {
            System.out.println("Wrong PIN");
        }

    }
}
