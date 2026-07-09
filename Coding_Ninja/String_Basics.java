public class String_Basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = "coding";
        String str2 = "coding";
        System.out.println(str1.concat(str2));  // it is used to plus the data like str1+str2;
        System.out.println(str1.compareTo(str2));  // it will compare that str1 is same or not with str2
        System.out.println(str1.charAt(3)); // it return the given index char
        System.out.println(str1.equals(str2));    //it compare the ascaii value of char and return int value
        System.out.println("Enter the string line which you want to Iterate :");
        String str3 = sc.nextLine();
        for(int i=0;i<str2.length();i++){
            System.out.println(str3.charAt(i));  // we can not use str3(i) to iterate the string -------------------->>
        }
    }
}
