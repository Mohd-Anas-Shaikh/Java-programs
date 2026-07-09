import java.util.Scanner;

public class Condition {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age of men :");
        int age = sc.nextInt();

        switch (age) {
            case 18:
                System.out.println("you are adult ");
                break;
            case 30:
                System.out.println("yor are 30 now ");
                break;
            case 55:
                System.out.println("you are 55 now ");
                break;
            default:
                System.out.println("you are choose wrong :");
                break;
        
        }

    }
}
