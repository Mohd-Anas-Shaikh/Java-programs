import java.util.Scanner;

public class FunctFibbo {
    static int fibbo(int n){
// fibbonacci series without recursion --------------->>>>>

int num1 =0; int num2 =1;
for(int i=0;i<n;i++){
        System.out.print(num1+ " ");
        int num3 = num1+num2;
        num1=num2;
        num2=num3;
    }
    
// fibbonacci series using recursion  method --------------->>>>>
    
    //     if(n<=1){
    //         return n;
    //     }
    //     return fibbo(n-1)+fibbo(n-2);
    // }
    public static void main(String[] args) {
        //fibbo(5);
//-------------------------------------------------------------------->>>
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Term :");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.print(fibbo(i)+" ");

        }
        

    }
}
