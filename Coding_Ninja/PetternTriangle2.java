/*Print the following pattern for the given number of rows.
   1
  232
 34543
4567654
*/

import java.util.Scanner;

public class PetternTriangle2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1;
        while(i<=n){
            int j=1;
            while(j<=n-i){
                System.out.print(" ");
                j++;
            }
            j =1;
            int k=i;
            while(j<=i){
                System.out.print(k);
                k++;
                j++;
            }

            j=1;
            int p =(2*i)-2;
            while(j<=i-1){
                System.out.print(p);
                p--;
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
