import java.util.Scanner;

public class Sum_Of_Array {
    public static int sum(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum =sum+arr[i];
        }
        return sum;

    }
        public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        for(int t=0;t<T;t++){
            int size =sc.nextInt();
            int [] arr = new int[size];

            //read the array ---

            for(int i=0;i<size;i++){
                arr[i] =sc.nextInt();
            }

            //sum the array---
            int val = sum(arr);
            
            System.out.print(val+" ");
        }


        }
}
