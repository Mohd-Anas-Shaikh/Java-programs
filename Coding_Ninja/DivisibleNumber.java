/*Write a program that takes a number as input and prints all its factors except 1 and the number itself.. 
 If the number has only two factors (1 and the number itself), then the program should print -1.
 */

import java.util.Scanner;

public class DivisibleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact =0;
        int i=2;
        while(i<n){
            if(n%i==0){
                fact++;
                System.out.print(i+" ");
            }
            i++;
         }
         if(fact==0){
             System.out.println("-1");
         }
    }
}
