class cons{
    int ph;
    public cons(){
        System.out.println("This is Constructor !");   //object call constructor automatically...
        ph =101;
    }
    int rollNo ;
    public cons(int rn){
        rollNo= rn;
    }
}


public class OopsConstructor {
    public static void main(String[] args) {
        cons C = new cons();
        System.out.println(C.ph);
        cons b = new cons(100);
        System.out.println(b.rollNo);
    }
    
}
