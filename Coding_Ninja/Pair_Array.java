import java.util.Scanner;

public class Pair_Array {
        public static void pair(int[] arr){
        int n= arr.length;
        
        for(int i=0;i<n-1;i++){
            for(int j =i+1;j<n;j++){
                System.out.println(arr[i]+" "+arr[j] );
            }

           

        }
    }

    
        public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int  arr[] = {1,2,3,4,5};
        pair(arr);



    }
}
