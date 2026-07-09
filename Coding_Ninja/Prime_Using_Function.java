import java.util.Scanner;

public class Prime_Using_Function {
        public static boolean isPrime(int n){
        int i=2;
        while(i<n){
            if(n%i==0){
                return false;
            }
            i++;
        }
        return true;
    }
    public static void prime(int n){
        for(int i=2;i<=n;i++){
            boolean Prime = isPrime(i);
            if(Prime){
                System.out.println(i);
            }
        }
    }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        prime(n);
        }
}
