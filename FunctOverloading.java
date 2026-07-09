public class FunctOverloading {

// This is function overloading where same function/method have diffrent parameters and argument!!!!--->>>

    static void overLoading(){
        System.out.println("This is Function Overloading ");
    }
    static void overLoading(int n){
        System.out.println("The number of student is :" + n);
    }
    public static void main(String[] args) {
        overLoading();
        overLoading(300);
        
    }
}
