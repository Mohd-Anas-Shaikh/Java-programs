public class Functmethd {
    static int newMethd(int x, int y){
        int z;
        if(x>y){
            z = x*y;
            return z;
        }
        else{
            z = x+y;
            return z;
        }
    }

    public static void main(String[] args){
        int a =10;
        int b =11;
        int c;
        c = newMethd(a,b);
        System.out.println(c);

    }
}
