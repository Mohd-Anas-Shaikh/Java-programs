import java.util.Scanner;

public class tempCodeRunnerFile {

    public static void main(String[] args) {
        System.out.println("enter the value :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i;
        int sum=0;
        for(i=1;i<=n;i++){
            sum = sum+2*i-1;
        }
        System.out.println(sum);
        
    }
}


