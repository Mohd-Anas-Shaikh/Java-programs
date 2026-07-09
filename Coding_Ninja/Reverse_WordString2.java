

//---------Reverse the String words on its Iniatial place---------------->>>>>>>>>>>>>>>>>

//import java.util.Scanner;
public class Reverse_WordString2 {
    public static String reverseWordWise(String input) {
		String str1="";
		String str2="";

		int i =0;
		while(i<input.length()){
			if(input.charAt(i)!=' '){
				str1=str1+input.charAt(i);
			}
			else{
				str2=str1+" "+str2;
				str1="";
			}

			i++;
		}

		str2= str1+" " + str2;
		return str2;


	}
    public static void main (String[] args) {
        String str = "Welcome in Coding Ninja";
        System.out.println(reverseWordWise(str));

        


        
    }
}
