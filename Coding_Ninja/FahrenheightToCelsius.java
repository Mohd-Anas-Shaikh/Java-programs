/*Given three values - Start Fahrenheit Value (S), End Fahrenheit value (E) and Step Size (W), 
you need to convert all Fahrenheit values from Start to End at the gap of W, 
into their corresponding Celsius values and print the table.
Hint : Use type casting */

import java.util.Scanner;

public class FahrenheightToCelsius {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
		int Fer = sc.nextInt();  // We assume Starting value as Fahrenheit--->>>>>>>>>>
		int E = sc.nextInt();
		int W = sc.nextInt();
		//int Fer = S;
		
		
		while(Fer<=E){
            int Cel = ((Fer-32)*5/9);
			System.out.println(Fer+" "+Cel);
			Fer +=W;
			
			
		}
    }

}