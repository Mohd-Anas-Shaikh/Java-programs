import java.util.Scanner;

public class Check_Fibbonacci_Number {
    public static void fibbo(int n){
        int num1=0,num2=1;
        while(num1<n){
            int num3 = num1+num2;
            num1=num2;
            num2=num3;
        }
        if(n==num1){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        fibbo(n);
    }
}
