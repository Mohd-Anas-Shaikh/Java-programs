public class Palindrom_String {
    public static void main(String[] args) {
        String str = "abaaaa";
        boolean isPalindrom =true;
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                isPalindrom = false;
                break;
            }
            
            i++;
            j--;
            
            
        }
        if(isPalindrom){
            System.out.println("This is Palindrom String :");
        }
        else{
            System.out.println("It is not Palindrom String :");
        }



//------we can also find palindrome string using reverse of string------------>>>>>>>>


        // String str = "aba";
        // String rev ="";
        // for(int i=0;i<str.length();i++){
        //     rev = str.charAt(i)+rev;
        // }
        // if(rev.equals(str)){
        //     System.out.println("It is palindrom ");
        // }
        // else{
        //     System.out.println("It not palindrom");
        // }
    }
}
