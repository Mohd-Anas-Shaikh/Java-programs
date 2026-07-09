/*Write a program to find x to the power n (i.e. x^n). Take x and n from the user. You need to print the answer.
Note : For this question, you can assume that 0 raised to the power of 0 is 1 */
import java.util.Scanner;

public class PowerOfValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pow = sc.nextInt();
        int mul=1;

        // mul = Math.pow(n,pow);   //---- we can also use this direct method to solve the problem-->>>
        //sout(mul);

        if(n==0&&pow==0){
            System.out.println(1);
            return;
        }
        for(int i=0;i<pow;i++){
            mul *=n;
        }
        System.out.println(mul);
    }    
}
