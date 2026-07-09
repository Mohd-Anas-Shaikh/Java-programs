public class VarArgs {
    static int varArg(int ...arr){  // this method act like array and store value in array--->>
        int sum=0;
        for(int a:arr){
            sum +=a;
        }
        return sum;
    }
    public static void main(String[] args) {
        //using varargs method method we can use multiple argument withoot defining the diffrent funcntion parameters-->>>
        
        System.out.println("The sum of two number is :"+ varArg(2,2));
        System.out.println("The sum of three number is :"+ varArg(2,2,3));
        System.out.println("The sum of four number is :"+ varArg(2,2,5,4));
    }
}
