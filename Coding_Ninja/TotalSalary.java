/*Write a program to calculate the total salary of a person. 
The user has to enter the basic salary (an integer) and the grade (an uppercase character), 
depending upon which the total salary is calculated as:

Total_salary = Basic + HRA + DA + Allow – PF
where :
HRA   = 20% of basic
DA    = 50% of basic
Allow = 1700 if grade = ‘A’
Allow = 1500 if grade = ‘B’
Allow = 1300 if grade = ‘C' or any other character
PF    = 11% of basic.
(NOTE):-
Round off the total salary and then print the integral part only. */


import java.util.Scanner;
public class TotalSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int basic = sc.nextInt();
        char grade = sc.next().charAt(0);
         double HRA = basic*0.20;
         double DA = basic*0.50;
         double PF = basic*0.11;
         int Allow;
         if(grade=='A'){
             Allow =1700;
         }
         else if(grade=='B'){
             Allow =1500;
         }
         else{
             Allow =1300;
         }
         double total = basic+HRA+DA+Allow-PF;
         System.out.println(Math.round(total));  // Mathe.round of use to print the integer part same as type casting.
                                                 // but its print nearest integer likr if value 2.8 = 3 or 2.4 = 2; nearest int value. 
                                                
    }
}
