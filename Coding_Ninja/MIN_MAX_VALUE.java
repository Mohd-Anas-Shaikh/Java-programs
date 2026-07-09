public class MIN_MAX_VALUE {
    public static int maxvalue(){
        int arr[] = {5,4,8,6,7,99,88};
        int min = 0;
        for(int i=0;i<arr.length;i++){
            if(min<arr[i]){
                min = arr[i];
            }
        
        }
        return min;

    }
    public static int minvalue(){
        int arr[] = {5,4,8,6,7,99,88};
        int max = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max>arr[i]){
                max = arr[i];
            }
        
        }
        return max;

    }

    public static void main (String[] args) {

        int n = maxvalue();
        System.out.println(n);
        int m = minvalue();
        System.out.println(m);


        }
}
