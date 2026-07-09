import java.util.Scanner;

public class Multiple_Pattern_Single_Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number :");
        int T = sc.nextInt();
        for(int t=1;t<=T;t++){
            int n = sc.nextInt();
            int i=n;
            while(i>=1){
                int j=1;
                while(j<=n-i){
                    System.out.print(" ");
                    j++;
                }
                j=1;
                while(j<=i){
                    System.out.print("* ");
                    j++;
                }
                i--;
                System.out.println();

            }
        }
    }
}
