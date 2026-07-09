import java.util.Scanner;

//--------multiplication of two number using fucntion------>>>>>>
public class FunctSum {
    // public static int sumFunt(int x,int y){
    //     return x*y;
    // }
    
    public static void factorial(int n){
        if(n<=0){
            System.out.println("Invalid  number ! ");
            return;
        }
        int fact =1;
        for(int i=1;i<=n;i++){
            fact = fact*i;
        }
        System.out.println("the factorial of the number is : " +fact);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // System.out.println("The multiplication of two number is :"+ sumFunt(a, b));

        System.out.println("enter the number of factorial :");
        int n = sc.nextInt();
        factorial(n);

    }
}
