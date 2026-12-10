import java.util.Scanner;

public class Larigo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        
        int g1 = sc.nextInt();
        int g2 = sc.nextInt();
        int g3 = sc.nextInt();
        int g4 = sc.nextInt();
        
        double average = (g1 + g2 + g3 + g4) / 4.0;
        
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
        
        if (average >= 90) {
            System.out.println("Descriptor: OutStanding");
        } else if (average >= 85) {
            System.out.println("Descriptor: Very Satisfactory");
        } else if (average >= 80) {
            System.out.println("Descriptor: Satisfactory");
        } else if (average >= 75) {
            System.out.println("Descriptor: Fairly Satisfactory");
        } else {
            System.out.println("Descriptor: Did Not Meet The Expectations");
        }
        
        if (average >= 98) {
            System.out.println("Honor: With Highest Honor");
        } else if (average >= 95) {
            System.out.println("Honor: With High Honor");
        } else if (average >= 90) {
            System.out.println("Honor: With Honor");
        } else {
            System.out.println("Honor: None");
        }
        sc.close();
    }
}