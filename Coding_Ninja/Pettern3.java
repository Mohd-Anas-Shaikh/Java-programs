/*Print the following pattern for the given N number of rows.
Pattern for N = 4
1
22
333
4444 */
import java.util.Scanner;

public class Pettern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
		int n = sc.nextInt();
	// 	int i=1;
	// 	while(i<=n){
	// 		int j=1;
	// 		while(j<=i){
	// 			System.out.print(i);  // its print the increament of (i) in each column--->>>>>>>
	// 			//System.out.print(j);  // its print the increament of (J) in each row--->>>>>>>
	// 			//System.out.print(j);  // its print the increament of (J) in each row--->>>>>>>
	// 			j++;
	// 		}
	// 		System.out.println();
	// 		i++;
    // }

//-------------------------Pettern another tyep------------------------------------------------------------------------------------------->>>
/*Print the following pattern for the given N number of rows.
Pattern for N = 4
1
21
321
4321 */

    //     int i=1;
	// 	while(i<=n){
    //         int k =i;
	// 		int j=1;
	// 		while(j<=i){
	// 			System.out.print(k);  // its print the increament of (k) in each column--->>>>>>>
    //             //k--;   //it will reverse the number of petter -------------->>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    //             k++;
	// 			j++;
	// 		}
	// 		System.out.println();
	// 		i++;
    // }


//--------------------------------another type of petter---------------------------.>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
/*Print the following pattern for the given N number of rows.
Pattern for N = 4
1
23
456
78910 */ 
		 int i=1;
         int k =1;
		 while(i<=n){
			 int j=1;
			 while(j<=i){
				 System.out.print(k);
				 k++;
				 j++;
			 }
			System.out.println();
			i++;

		 }



//--------------------------print number right half pettern -------------->>>>>>>>>>>>>>>>>>>>>

		    while(i<=n){
            int j=1;
            while(j<=i-1){
                System.out.print(" ");
                j++;
            }
            j =1;
            int k=n-i+1;
            while(j<=n-i+1){
                System.out.print(k);
                k--;
                j++;
            }
            System.out.println();
            i++;
        }

}
}