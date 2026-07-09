public class StringBuilders {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("MohdAnas");
        
//charAt ----this method used to print index value------>>>>

        System.out.println(sb.charAt(0));

//setcharAt ---it is used change the string letter using index value --->>

        sb.setCharAt(0,'t');
        System.out.println(sb);
        
//insert method used to add the str value using index value without delete the character--->>>
        sb.insert(0, 'M');
        System.out.println(sb);
        
// To delete the char value we used delete method using index value--->>>>>>>
        sb.delete(1,2);   // we delete the index of 1 that is "t" it does not select end index given value--->>
        System.out.println(sb);
    }
}
