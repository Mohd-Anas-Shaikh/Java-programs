import java.util.Scanner;

public class Binary_To_Decimal_Convert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp,temp1=1,ans =0;
        while(n>0){
            temp = n%10;
            ans += temp*temp1;
            temp1 = temp1*2;
            n = n/10;
        }
        System.out.println(ans+" ");
    } 
}
