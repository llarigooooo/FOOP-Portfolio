import java.util.Scanner;

public class Larigo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String leader = input.nextLine();
        int groupSize = input.nextInt();
        int travelTime = input.nextInt();
        double budget = input.nextDouble();
        
        double boatFare = groupSize * 30.00 * 2;
        double entranceFee = groupSize * 150.00;
        double cottageFee  = 1500.00;
        
        double total = boatFare + entranceFee + cottageFee;
        double perPerson = total / groupSize;
        
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        
        boolean withinBudget = perPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + leader);
        System.out.println("Group Size: " + groupSize);
        
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottageFee);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson); 
        
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.println("Within Budget: " + withinBudget);
        
        input.close();
    } 
}