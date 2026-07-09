import java.util.Scanner;

public class MarkPercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Subject 1 Mark :");
        float a = sc.nextInt();
        System.out.println("Enter the Subject 2 Mark :");
        float b = sc.nextInt();
        System.out.println("Enter the Subject 3 Mark :");
        float c = sc.nextInt();
        System.out.println("Enter the Subject 4 Mark :");
        float d = sc.nextInt();
        float p = (a+b+c+d)/4;
        System.out.println("The Percentage of all Marks is :");
        System.out.print(p);
    }
    
}
