import java.util.Scanner;

public class Pattern5 {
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
                k--;
                j++;
            }

            j=2;

            //int p =j+1;
            while(j<=i){
                System.out.print(j);  //(p)
                //p--;
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
