import java.util.Scanner;
public class Larigo {
    public static void main(String[] args) {
        final double PRICE = 285.00;
        final int PACK_SIZE = 5;
        
        Scanner sc = new Scanner(System.in);
        
        int shirts = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        String size = sc.nextLine();
        double paid = sc.nextDouble();
        
        char sizeLetter = size.charAt(0);
        int packs = shirts / PACK_SIZE;
        int loose = shirts % PACK_SIZE;
        double total = shirts * PRICE;
        double balance = total - paid;
        int percent = (int) (paid / total * 100);
        boolean fullyPaid = paid >= total;
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", sizeLetter);
        System.out.printf(" Shirts: %d%n", shirts);
        System.out.printf("Loose Shirts: %d%n", PACK_SIZE, packs);
        System.out.printf("Total Cost: %.2f%n", loose);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
        
        
    }
}