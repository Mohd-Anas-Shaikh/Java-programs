public class ReverseString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Anas");
        int n = sb.length();
        for(int i=0;i<n/2;i++){
            int front =i;
            int last =n-1-i;
            char f = sb.charAt(front);
            char l = sb.charAt(last);
            sb.setCharAt(front, l);
            sb.setCharAt(last, f);
        }
        System.out.println(sb);


// other way to reverse string using index value--------------
        // String str = "anas";
        // for(int i =str.length()-1;i>=0;i--){
        //     System.out.print(str.charAt(i));
        // }
    }
}
