public class IncrementOperator {
    public static void main(String[] args) {
        System.out.println("-----------------INCREMENTAL ORDER ------------");
        int a=10;
        System.out.println(a++);  // print 10 becoz first print then increment
        System.out.println(a);  // print 11 becoz here we print increment value in above line
        int b =a++;
        System.out.println(b); // here we print 11 becoz first we store in b then increment
        System.out.println(a); // here we print 12 becoz first we store in b then increment then print the value.

    // Decremental Operator -----------------------------------------------------------------------------------------------------//
        System.out.println("-----------------DECREMENTAL ORDER ------------");
        int c =10;
        System.out.println(c--);  // here we print 10 becoz first we print then Decrement
        System.out.println(c);  // print 9 becoz here we print Decrement value in above line
        int d =c--;
        System.out.println(d); // here we print 9 becoz first we store in b then Decrement.
        System.out.println(c); // here we print 8 becoz first we store in b then Decrement then print the value.
    }
}
