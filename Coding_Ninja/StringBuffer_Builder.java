public class StringBuffer_Builder {
    public static void main(String[] args) {
        StringBuffer str = new StringBuffer("anas"); // this buffer change string in mutable also used multiple method and it is synchronized
        str.append("shaikh");
        str.delete(4, 8);
        str.reverse();
        System.out.println(str);
        StringBuilder str2 = new StringBuilder("Mohd"); // it is also change string in mutable but we cannot use method in this, unsynchronized string
        str.reverse(); // it is not work 
        System.out.println(str2);
    }
}
