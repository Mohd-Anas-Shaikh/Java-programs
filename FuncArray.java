public class FuncArray {

// We will change the element of the array using fucntion but we can not change the value of simple integer--->>
 
    public static void arrFucnt(int arr[]){
        arr[0] =15;
    }
    public static void main(String[] args) {
        int [] arr ={55,44,36,87};
        arrFucnt(arr);
        for(int i =0;i<arr.length;i++){

            System.out.print(arr[i]+ " ");
        }
    }
}
