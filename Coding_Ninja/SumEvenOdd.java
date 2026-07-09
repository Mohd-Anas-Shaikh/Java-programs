/*Write a program to input an integer 'n' and print the sum of all its even digits and the sum of all its odd digits separately.
Digits mean numbers, not places! That is, if the given integer is "132456", 
even digits are 2, 4, and 6, and odd digits are 1, 3, and 5. */

import java.util.Scanner;

public class SumEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.close();
        int n = sc.nextInt();
        int soe=0,soo=0;
        while(n!=0){
            int val = n%10;
            if(val%2==0)
            {soe+=val;}
            else if(val%2!=0){
                soo +=val;
            }
            n = (int)n/10;
        }
        System.out.println(soe+" "+soo);

    }
}
