public class ArrayBasic {
    public static void main(String[] args) {
        //int [] array = new int[5]; ---------1st method to declare the array>>
        //int [] array;
        //array = new int[5]; -----second method to declare the array>
        
        
//---------print all element of array using for loop-->>>>>>>>
        
        int array[] = {1,3,5,8};
        int l = array.length;
        for(int i=l-1;i>=0;i--){
        //for(int i=0;i<=l;i++){
            System.out.println(array[i]);
            }
        
        
//---------print all element of array using for-each  loop-->>>>>>>>

            // for(int element:array){
            //     System.out.println(element);
            // }
    }

}
