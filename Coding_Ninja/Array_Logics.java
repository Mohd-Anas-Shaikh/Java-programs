import java.util.Scanner;

public class Array_Logics {
        // public static void linearSearch(int[] arr){

    // //-----For first condition function------------->>>>>>>>>>>>>>>>>>1111111111111111111111>>>>
    
    //     for(int i=0;i<arr.length;i++){
        //         arr[i]++;
        //         System.out.println(arr[i]);
        //     }
        
        // }
        
        //-=======================================================================================================
        
        
        // public static void Search(int[] arr){

//-----For Second condition function------------->>>>>>>>>>>>>>>>>>22222222222222222222222>>>>

//     for(int i=0;i<arr.length;i++){
    //         arr = new int[5];   // new object initialize to arr--->>>
    //         arr[0]=145;
           
    
    //     }
    //     System.out.println(arr[0]);  /// its print 145 beecoz of new array object -->>
    // }
    
    //====================================================================================================================>>
    
    public static int[] Search2(int[] arr){

        //-----For Third condition function------------->>>>>>>>>>>>>>>>>>2333333333333333333333333333333333333333>>>>
        
        for(int i=0;i<arr.length;i++){
            arr = new int[5];   // new object initialize to arr--->>>
            arr[0]=145;
           

        }
        return arr; /// its return the change value to main function using return type variable------
    }

    
        public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int  arr[] = {1,2,3,4,5};
        //linearSearch(arr);    //for first condition ----------->>>>>>>>>>>>>>>>>>>>>>>


//-------------For Second condition pass by reference----->>>

            // Search(arr);
            // System.out.println(arr[0]);

//-------------For Third condition pass by value using return----->>>

            arr=Search2(arr);
            System.out.println(arr[0]);
//==============================================================================================
        
        // int [] array = new int[5];
        // array[1]=10;
        // System.out.println(array[1]);   //it will print 10 becoz of above condition>>>>>>>>>>>>>>>>>>>>>

        // array =new int [2];  // now we intialize new object it will create new array where all index value are zero>>>>>
        // System.out.println(array[1]);   /// it will print zero becoz of new object---



    }
}
