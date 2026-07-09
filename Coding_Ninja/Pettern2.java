import java.util.Scanner;

import javax.sound.midi.Soundbank;

public class Pettern2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
		int i=1;
		while(i<=n){
			int j=1;
			while(j<=n){
				//System.out.print(j);       // its print n= n+1 value in each line --->>>>>>>>>>>>>>>>>>>>>>>>>>
				//System.out.print(i);       // its print i= i+1 value in each row --->>>>>>>>>>>>>>>>>>>>>>>>>>
				System.out.print(n-j+1);    // its print n=n-1 value in each line --->>>>>>>>>>>>>>>>>>>>>>>>>>
                 
				j++;
			}
			System.out.println();
			i++;

		}
    }
}
