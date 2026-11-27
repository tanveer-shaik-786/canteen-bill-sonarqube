package canteen;

import java.util.Scanner;

public class Canteenbill {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = 0;
        double x = 0;
        int unused = 100;

        System.out.print("Enter item number: ");
        a = sc.nextInt();

        System.out.print("Enter quantity: ");
        int q = sc.nextInt();

        if (a == 1) {
            x = 100 * q;
        } else if (a == 2) {
            x = 150 * q;
        } else if (a == 3) {
            x = 50 * q;
        } else if (a == 4) {
            x = 80 * q;
        } else {
            System.out.println("Invalid item");
        }

        double tax = x * 0.05;
        double total = x + tax;

        System.out.println("Item price: " + x);
        System.out.println("Tax: " + tax);
        System.out.println("Total bill: " + total);

        sc.close();
    }
}
