import java.util.Scanner;

public class MatrixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Question 4:---sum the two matrix value --->>>>>>>>>>>>>

        // int mat1[][] = {{2,3,5},{5,6,7}};
        // int mat2[][] = {{6,4,2},{7,1,9}};
        // int mat3[][] = {{0,0,0},{0,0,0}};
        // for(int i=0;i<mat1.length;i++){
        //     for(int j=0;j<mat2[i].length;j++){
        //         mat3[i][j] = mat1[i][j]+mat2[i][j];
        //         System.out.print(mat3[i][j]);
        //         System.out.print(" ");
        //     }
        //     System.out.println("\n");
        // }

        //---Question 5:--- input the size and element of array-->>>

        System.out.println("enter the size of array :");
        int size = sc.nextInt();
        int arry[] = new int[size];

        System.out.println("enter the element of array :");
        for(int i=0;i<arry.length;i++){
            arry[i] = sc.nextInt();
        }
        System.out.println("The elements inside the array are :");
        for(int i =0;i<arry.length;i++){
            System.out.print(arry[i]);
            System.out.print(" ");
        }


    }
    
}
