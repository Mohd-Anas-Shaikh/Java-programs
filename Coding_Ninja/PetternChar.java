import java.util.Scanner;

public class PetternChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
		int n = sc.nextInt();
		int i=1;
		while(i<=n){
			int j=1;
			char k = (char)('A'+i-1);
			while(j<=n){
				//System.out.print((char)('A'+j-1)); // it will print char ABCD in each row------>>>>>>>>>>>>>>>>>
				System.out.print(k);  // this line using (k) char print ABCD and change every line with starting point of last line>>>>>>
				k++;
				j++;
			}
			System.out.println();
			i++;
    }
    }
}
