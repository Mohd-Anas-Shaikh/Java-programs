import java.util.Scanner;

public class SquareRoot_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        int temp =0;
        while(temp*temp<=n){
            temp++;
        }
        temp--;
        System.out.println(temp);
    }
}
