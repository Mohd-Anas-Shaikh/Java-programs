public class String_Find_word {
    public static void main(String[] args) {
        String str = "coding Ninja from gurugram";
        if(str.length()==0){
            System.out.println(0);
        }
        String str1="";
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch!=' '){
                str1=str1+ch;  // according to question we did not need of this line but it will help to iterate and select the particular word
            }
            else{
                count++;
                str1="";
            }
        }
        count=count+1;
        System.out.println(count);
    }
}
