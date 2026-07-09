import java.util.Scanner;

public class Triangle0_1_Pettern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n= sc.nextInt();
        int i=1;
        while(i<=n){
            int j=1;
            while(j<=i){
                int sum = i+j;
                if(sum%2==0){
                    System.out.print(1);
                }
                else{
                    System.out.print(0);
                }
                j++;
            }
            System.out.println();
            i++;    
           }
    }
}
