public class P_setString {
    public static void main(String[] args) {
        //replace the space from underscore------------
        String txt = "My name is   anas  thanks";
        // System.out.println(txt.replace(" ","_"));
        
        //found the double and triple space in string ----->>>>>>>>
        
        System.out.println(txt.indexOf("  "));
        System.out.println(txt.indexOf("   "));



    }
}
