import java.util.Scanner;

public class Larigo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print(" How many grades will you input?");
        int numGrades = sc.nextInt();
        
        int passCount = 0;
        int failCount = 0;
        
        for (int i = 1; i <= numGrades; i++) {
            System.out.print("Enter Grades " + 1 + ": ");
            double grades = sc.nextDouble();
            
            if (grades >= 75) { 
                passCount++;
            } else {
              failCount++;  
            }    
        }
        System.out.println("\nResults");
        System.out.println("Pass " + passCount);
        System.out.println("Fail " + failCount);
        
        sc.close();
        
        
    }
}