/*Print the following pattern for the given N number of rows.
Pattern for N = 5
E
ED
EDC
EDCB
EDCBA */

import java.util.Scanner;

public class PetternChar3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
		int i=1;
		while(i<=n){
			int j=1;
			char k = (char)('A'+n-1);
			while(j<=i){
				System.out.print(k);
				k--;
				j++;
			}
			System.out.println();
			i++;
	    }   
    }
}
