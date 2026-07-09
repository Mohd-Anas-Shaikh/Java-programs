public class BitWiseOperator {
    public static void main(String[] args) {
        System.out.println(1&1);  // AND BitWise Operator
        System.out.println(1^1);  // XOR ,,,,
        System.out.println(1|1);  // OR ----
        System.out.println(~1);   // NOT (Compliment operator)
        System.out.println(34<<1);   // left shift the value multiply value by 2(Not all time/Cases)
        System.out.println(34>>2);   // Right shift the value divided by 2 , two times becoz we shift by 2 (Not all time/Cases)
        System.out.println(-4>>1);   // left shift in negative value 1110000100*100(2)
        System.out.println(-4>>1);   // right shif in negative value 1110000100/100(2)
    }
}
