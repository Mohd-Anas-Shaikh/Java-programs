//package coding_ninja_dsa;
class Sum{
    private int age;
    public int setage(int a){
        return age =a;
    }
    String s ; 
    public int getage(){
        return age;
    }

}


public class OopsBasic {
    public static void main(String[] args) {
        Sum s = new Sum();
        s.setage(56);
        System.out.println(s.getage());
    }
}


