import java.util.Scanner;

public class AvgFunct {
    static int  avgSub(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum = sum+arr[i];
            
        }
        return sum/arr.length;
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int size = sc.nextInt();
        int arry[] = new int[size];
        System.out.println("Enter the element in Array :");
        for(int i=0;i<arry.length;i++){
            arry[i] = sc.nextInt();
        }
        System.out.println("The avg of array is : "+ avgSub(arry));      

    }
}
