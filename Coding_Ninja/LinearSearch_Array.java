import java.util.Scanner;

public class LinearSearch_Array {
        public static int linearSearch(int[] arr, int x){
        int i=0;
        for(i=0;i<arr.length;i++){
            if(arr[i]==x){
                return i;
            }
        }
        return -1;
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many array you want to print :");
        int T= sc.nextInt();
        for(int t=0;t<T;t++){
            System.out.println("Enter the size of array :");
            int size =sc.nextInt();
            System.out.println("Enter Element inSide the array :");
            int [] arr = new int[size];

            //read the array ---
            
            int i=0;
            for(i=0;i<size;i++){
                arr[i] =sc.nextInt();
            }
            System.out.println("Enter the element which you want to search in array :");
            int x = sc.nextInt();
            //int val = linearSearch(arr, x);   // call by value-------->>>
            System.out.println("The Index value of given number is :" + linearSearch(arr, x));  // call by reference----
            
        }


        }
}
