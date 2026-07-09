import java.util.Scanner;
public class PrimeNumber{
//--------------------------------Ptint Prime Number between 0 to n number ------------------->>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

    // public static boolean isPrime(int n){
    //     if(n<=1) return false;
    //     for(int i=2;i<n;i++){
    //         if(n%i==0) return false;
    //     }
    //     return true;
    // }
//---------------------------------------------------------------------------------------------------------function represend below--->>
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number :");
        // int n = sc.nextInt();
        // int i =2;
        // while(i<n){
        //     if(n%i==0){
        //         System.out.println("The number is not a Prime ");
        //             return;
        //     }
        //     else{
        //         i=i+1;
        //     }
        // }
        // System.out.println("This number is a Prime ");


//--------------------------------Ptint Prime Number between 0 to n number ------------------->>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
        int n = sc.nextInt();
        // for(int i=0;i<=n;i++){
        //     if(isPrime(i)){
        //         System.out.print(i+" ");
        //     }
        // }


// ----------------------------------without funtion print Prime number 0 to n------------->>>>>>>

        for(int i=2;i<=n;i++){
            boolean isPrime = true;
            for(int j=2;j<i;j++){
            if(i%j==0) {
            isPrime = false;
            }
        
        }
        if(isPrime==true){
            System.out.println(i);
        }
    }
        
    }
}
