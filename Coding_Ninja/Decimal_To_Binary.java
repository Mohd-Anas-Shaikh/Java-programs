import java.util.Scanner;

public class Decimal_To_Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long binary=0, pow=1;
        while(n>0){
            int temp = n%2;
            binary+= temp*pow;
            pow =pow*10;
            n = n/2;
        }
        System.out.println(binary);
    }
}
