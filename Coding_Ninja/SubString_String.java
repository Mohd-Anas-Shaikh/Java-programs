/*For a given input string(str), write a function to print all the possible substrings.
A substring is a contiguous sequence of characters within a string. 
Example: "cod" is a substring of "coding". Whereas, "cdng" is not as the characters taken are not contiguous */
 

public class SubString_String {
    public static void main(String[] args) {
        String str = "Anas";
        int n = str.length();
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                System.out.println(str.substring(i, j+1));  // the i is inclusiv and the j+1 is exclusive thats why we use j+1 --->>>
            }
        }
    }
}
