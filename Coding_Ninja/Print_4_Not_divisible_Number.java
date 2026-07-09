import java.util.Scanner;

public class Print_4_Not_divisible_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        int count=1;
        int sum=0;
        for(int i=1;count<=n;i++){
            sum = 3*i+2;
            if(sum%4!=0){
                System.out.print(sum+" ");
                count++;
            }
        }
    }
}
