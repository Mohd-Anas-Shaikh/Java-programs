/*Print the following pattern for the given N number of rows.

Pattern for N = 4
4444
4444
4444
4444 */

import java.util.Scanner;

public class Pettern1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 int i=1;
		 while(i<=n){
			 int j=1;
			 while(j<=n){
				 System.out.print(n);  // if we use (#) or (*) at  the aplace of n then its print itself.---
				 j++;
			 }
			System.out.println();
			i++;

		 }
    }
}
