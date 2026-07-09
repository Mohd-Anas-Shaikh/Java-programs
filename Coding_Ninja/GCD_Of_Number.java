import java.util.Scanner;

public class GCD_Of_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int T = sc.nextInt();
        for(int t=1;t<=T;t++){
            int x = sc.nextInt();
            int y = sc.nextInt();

            while(y!=0){
                int temp=y;
                y= x%y;
                x=temp;
            }
            System.out.println(x);
        }
    }
}
