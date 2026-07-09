class Finally{
    final int rollNo;  //we can initialize rollNo value here also..!
    public Finally(int rn){
        rollNo=100;
        System.out.println(rn);
    }
}
class Thiskey{
    final int age;
    public Thiskey(int age){
        this.age = age;
        System.out.println(this);
        System.out.println(age);
        
    }
}

public class Finally_This {
    public static void main(String[] args) {
        Finally fn = new Finally(101);
        System.out.println(fn.rollNo);
        //this keyword exmaple---
        Thiskey th = new Thiskey(105);
        System.out.println(th);

        
    }
}
