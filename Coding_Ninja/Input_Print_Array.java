import java.util.Scanner;

public class Input_Print_Array {    
    // public static void input(int n,int[]arr,Scanner sc){
    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    // }
    // public static void print(int[] arr){
    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i]+" ");
    //     }

    // }
    //     public static void main (String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n =  sc.nextInt();
    //     int [] arr = new int[n];
    //     input(n, arr, sc);
    //     print(arr);
    //     }




//<<<<<<<<<===============================THIS IS OTHER WAY WAY TO USING RETURN TYPE DOIN SAME CODE=============================>>>>>>>>>>>>>>>>>>>>


    public static int[] input(){
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        return arr;
    }
    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
        public static void main (String[] args) {

        int[] arr = input();
        print(arr);
        }
    }

