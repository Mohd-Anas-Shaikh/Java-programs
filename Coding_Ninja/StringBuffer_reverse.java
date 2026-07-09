public class StringBuffer_reverse {
    public static void main(String[] args) {
        StringBuffer str = new StringBuffer("anas"); // this buffer change string in mutable also used multiple method and it is synchronized
        int n = str.length();
        String rev ="";
        for(int i=0;i<n;i++){
            rev = str.charAt(i)+rev;
        }
        System.out.println(rev);
    }
}
