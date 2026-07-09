/*Write a Pattern to print sum of "j"  --
1=1
1+2=3
1+2+3=6
1+2+3+4=10
 */

import java.util.Scanner;

public class PatternSymOfNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int i=1;
        while(i<=n){
            int j=1;
            int sum=0;
            while(j<=i){
                sum =sum+j;
                if(j<i){
                    System.out.print(j+"+");
                }
                else{
                    System.out.print(j+"="+sum);
                }

                j++;
            }
            System.out.println();
            i++;
        }
    }
}
