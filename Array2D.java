public class Array2D {
    public static void main(String[] args) {
        int arr[][][]= new int[2][3][3];

        arr[0][0][0] = 101;
        arr[0][0][1] = 102;
        arr[0][0][2] = 103;

        arr[0][1][0] = 201;
        arr[0][1][1] = 202;
        arr[0][1][2] = 203;

        arr[0][2][0] = 301;
        arr[0][2][1] = 302;
        arr[0][2][2] = 303;
        
        arr[1][0][0] = 401;
        arr[1][0][1] = 402;
        arr[1][0][2] = 403;
        
        arr[1][1][0] = 501;
        arr[1][1][1] = 502;
        arr[1][1][2] = 503;
        
        arr[1][2][0] = 601;
        arr[1][2][1] = 602;
        arr[1][2][2] = 603;

        //int m= arr.length;
        for(int i=0;i<arr.length;i++){
            for(int j= 0;j<arr[i].length;j++){
                for(int k=0;k<arr[i][j].length;k++){
                    System.out.print(arr[i][j][k]);
                    System.out.print(" ");
                }
                System.out.println("\n");
            }
        }

        // arr[0][0]= 101;
        // arr[0][1]= 102;
        // arr[0][2]= 103;
        // arr[1][0]= 201;
        // arr[1][1]= 202;
        // arr[1][2]= 203;
        // int l = arr.length;
        // for(int i=0;i<=l;i++){
        //     for(int j=0;j<=l;j++){
        //         System.out.print(arr[i][j]);  //for(int j=0;j<arr[i].length;j++)  -----we can used this also>>
        //         System.out.print(" ");
        //     }
        //     System.out.println("\n");
        // }
        

    }
}
