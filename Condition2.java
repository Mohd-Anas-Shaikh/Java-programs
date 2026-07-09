import java.util.Scanner;

public class Condition2 {
    public static void main(String[] args) {
        //find the pass or faild student---------->>>>>

        Scanner sc = new Scanner(System.in);
        // System.out.println("enter the subject 1 mark :");
        // int a = sc.nextInt();
        // System.out.println("enter the subject 2 mark :");
        // int b = sc.nextInt();
        // System.out.println("enter the subject 3 mark :");
        // int c = sc.nextInt();
        // System.out.println("enter the subject 4 mark :");
        // int d = sc.nextInt();

        // float avg = (a+b+c+d)/4.0f;
        // System.out.println("The average of total number is :"+ avg);

        // if(avg>=40 && a>=33 && b>=33 && c>=33 && d>=33){
        //     System.out.println("Congratulation You are pass the exam !");
        //     }
        //     else{
        //         System.out.println("you are failed try next time !");
        //     }

        //--------------------------------------------------------------------------------------------------------------//
        // To find the income tax department percentage---------------->>>>>>>>>>>>>>>>>>>

        System.out.println("enter the income tax of Employe :");
        int a = sc.nextInt();
        if(a>=25000 && a<30000){
            int b = (a/100)*5;
            System.out.println("your 5% tax on value of " +a+ " is :"+ b);
        }
        else if(a>=30000 && a<50000){
            int b = (a/100)*5;
            System.out.println("your 10% tax on value of  " +a+ " is :"+ b);
        }
        else if(a>=50000 && a<75000){
            int b = (a/100)*5;
            System.out.println("your 15% tax on value of  " +a+ " is :"+ b);
        }
        else{
            System.out.println("you entered wrong value :");
        }
    }
}
