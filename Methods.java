public class Methods {
    public static void main(String[] args) {
        String name = "ANAS";
        String lname = "    SHAIKH      ";

        //# lenght method 

        // int value = name.length();
        // System.out.println(value);
        //-------------------------------------------->>>>

        //# TolowerCase------------>

        //String lname = name.toLowerCase();
        //System.out.println(lname);
        //System.out.println(name.toLowerCase());  //-------another method>>>>> 

        //# trim method -->>>>>>>>>

        // System.out.println(lname.trim());

        // //#substrim method -------->>>>>>>>>>

        System.out.println(name.substring(2));

        // //# use start and end pint in subtring ------->>>>>>>>>>

        // System.out.println(name.substring(1,3));

        // //# replace method--------------------------->>>>>>>>>>>>>>>>>>

        // System.out.println(name.replace("A", "H"));
        // System.out.println(name.replace("A", "AA"));

        // //#startswith methods---------->>>>>>>>>>>>>>>>>>>>
        
        // System.out.println(name.startsWith("A"));
        
        // //#endswith methods---------->>>>>>>>>>>>>>>>>>>>
        
        // System.out.println(name.startsWith("N"));

        //# charat method ----------->>>>>>>>>>>>>>>>>>>>

        // System.out.println(name.charAt(2));

        // //#indexof method ------------>>>>>>>>>>>>>>>>

        // System.out.println(name.indexOf("N"));
        
        // System.out.println(name.indexOf("A",1));  // search after given index value.

        // //# lastindex method --------->>>>>>>>>>>>>>>>>

        // System.out.println(name.lastIndexOf("S"));
        
        //System.out.println(name.lastIndexOf("A", 1));  // search using index value.

        // //# equal method ---_------------>>>>>>>>>>>>>>

        // System.out.println(name.equals("ANAS"));
        // System.out.println(name.equals("anas"));  // to check the equality between given string.

        // //#equalsignorcase method , mean case sensative does not metter.------->>>>>>>

        // System.out.println(name.equalsIgnoreCase("anAs"));
        
    }
}
