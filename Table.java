import java.util.Scanner;

public class Table{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of table :");
        int n = sc.nextInt();
        for(int i=1;i<=10;i++){
            int mul = n*i;
            System.out.println("the table of number given number is :"+mul);
        }
//--------------------find the sum of table value---->>>>>>>>>>>>>>>

        int n=4;
        int mul =0;
        for(int i=1;i<=10;i++){
            mul = mul+(n*i);
            System.out.println(mul);
        }
        
    }
}
