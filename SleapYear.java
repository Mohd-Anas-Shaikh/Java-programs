import java.util.Scanner;

public class SleapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Starting year :");
        int Syear = sc.nextInt();
        System.out.println("Enter the Ending  year :");
        int Eyear = sc.nextInt();

        int n =0;
        for(int year = Syear; year<=Eyear; year++){
            if(year%100==0 && year%400==0 || year%100!=0 && year%4==0){
                n++;
            }

        }
        System.out.println("The leap year between " + Syear +" To "+ Eyear +" is "+n);

    }
}
