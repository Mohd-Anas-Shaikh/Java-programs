import java.util.Scanner;

public class Number_And_Star_MIx_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        int i=1;
        while(i<=n){
            int j=n;
            while(j>=1){
                if(j==i){
                    System.out.print("*");
                }
                else{
                    
                    System.out.print(j);
                }
                j--;
            }
            i++;
            System.out.println();
        }
    }
}
