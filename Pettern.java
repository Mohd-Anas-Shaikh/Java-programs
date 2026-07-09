import java.util.Scanner;

public class Pettern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // int i;
        // for(i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.print("\n");
        // }
        //-------------------------------------------------------------
        // int i;
        // for(i=5;i>=1;i--){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(" ");
        //     }
        //     for(int k=0;k<i;k++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        //-------------write a program to sum to find sum of first even number>>>>>>>>>

        // System.out.println("enter the value :");
        // int n = sc.nextInt();
        // int i;
        // int sum=0;
        // for(i=1;i<=n;i++){
        //     sum = sum +2*i;
        // }
        // System.out.println(sum);

        //-------------write a program to sum to find sum of first even number by user>>>>>>>>>
        
        
        // System.out.println("enter start value :");
        // int n = sc.nextInt();
        // System.out.println("enter end value :");
        // int m = sc.nextInt();
        // int i;
        // int sum=0;
        // for(i=n;i<=m;i++){
        //     if(i%2==0){
        //         sum = sum+i;
        //     }
            
        // }
        // System.out.println(sum);
//-------------left half pyramid pettern------>>>>>>>>>>>>>>>>>>

        int n =4;
        for(n=1;n<=4;n++){
            for(int j=1;j<n;j++){
                System.out.print(" ");
            }
            
            for(int k=0;k<=4-n;k++){
                System.out.print("*");
                
            }
            System.out.println();
        }

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        
        // System.out.println("enter the pettern value :");
        // int n = sc.nextInt();
        // for(int i=n;i>=1;i--){
        //     for(int j=1;j<i;j++){
        //         System.out.print(" ");
        //     }
        //     for(int k=0;k<=n-i;k++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
//-----------------     -                  -      -- - -----------------------
    // int i =5;
    // for(i=1;i<=5;i++){
    //     for(int j=1;j<i;j++){
    //         System.out.print(" ");
    //     }
    //     for(int k=0;k<=5-i;k++){
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    // }

//------------------------------------------------------------------------------------------

    // int n =5;
    // int i;
    // for(i=0;i<n;i++){
    //     for(int j=0;j<n-i;j++){
    //         System.out.print(" ");
    //     }
    //     for(int k=1;k<=i*2+1;k++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    // }


    //-------------------------------------------side by side pyramid----->>>>>>>>>>>>>>



    // int n =5;
    // int i;
    // int j;
    // int k;
    // for(i=0;i<n;i++){
    //     for(j=1;j<n-i;j++){
    //         System.out.print(" ");
    //     }
    //     for(k=1;k<=i*2+1;k++){
    //         System.out.print("*");
    //     }
        
    //     for(j=1;j<2*(n-i);j++){
    //         System.out.print(" ");
    //     }
        
    //     for(k=1;k<=i*2+1;k++){
    //         System.out.print("*");
    //     }
    //         System.out.println();
    // }

    }
}

