import java.util.Scanner;

public class Half_DiamondNumberPattern {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = s.nextInt();
        System.out.println("*");
        int i=1;
        while(i<=n){
            System.out.print("*");
            int j=1;
            while(j<=i){
                System.out.print(j);
                j++;
            }
            int k=i-1;
            while(k>=1){
                System.out.print(k);
                k--;
            }
            System.out.print("*");
            System.out.println();
            
            i++;
        }
        i=n-1;
        while(i>=1){
            System.out.print("*");
            int j=1;
            while(j<=i){
                System.out.print(j);
                j++;
            }
            int k=i-1;
            while(k>=1){
                System.out.print(k);
                k--;
            }
            System.out.print("*");
            System.out.println();
            
            i--;
        }
        System.out.println("*");
    }
}
