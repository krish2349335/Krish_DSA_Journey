import java.net.StandardSocketOptions;
import java.util.Scanner;

public class TwoD_ARRAY {
    public static void main(String[] args) {
        ///  Input -- Output
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of row  ");
        int n1 = sc.nextInt();
        System.out.println("enter the no of col");
        int m1 = sc.nextInt();
        int arr[][] = new int[n1][m1];
        for (int i = 0; i < n1; i++) {
            System.out.println("enter the elements of " + (i + 1) + " row !");
            for (int j = 0; j < m1; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m1; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        ///  LOGIC : Sum Of All Elements
//        int sum =0;
//        for(int i=0;i<n1;i++){
//            for(int j=0;j<m1;j++) {
//                 sum = sum + arr[i][j];
//            }
//            }
//        System.out.println("sum of all elememts is :" + sum);

        /// LOGIC : Largest Element In Matrix
//        int max = 0;
//        for(int i=0;i<n1;i++){
//            for(int j=0;j<m1;j++) {
//                if(arr[i][j] > max){
//                    max = arr[i][j];
//                }
//            }
//            }
//        System.out.println("max element is :" + max );

        ///  LOGIC: Smallest Element In Matrix
//        int min = arr[0][0];
//        for(int i=0;i<n1;i++){
//            for(int j=0;j<m1;j++) {
//                if(arr[i][j]  <min){
//                    min = arr[i][j];
//                }
//            }
//        }
//        System.out.println("min element is :" + min);

        ///  LOGIC: Search In Matrix
//        int key = sc.nextInt();
//        int a =0 , b=0;
//        boolean found =  false;
//        for(int i=0;i<n1;i++) {
//            for (int j = 0; j < m1; j++) {
//                if (key == arr[i][j]) {
//                    found = true;
//                    a = i;
//                    b = j;
//
//                    break;
//                }
//
//            }
//        }
//            if(found){
//                System.out.println("key found at " + "row no" + " " +  a + " " +  "col no" + " " +b);
//            }
//            else{
//                System.out.println("false");
//            }


        ///  LOGIC : ROW_SUM OF MATRIX
//        for(int i=0;i<n1;i++) {
//            int Row_sum = 0;
//            for (int j = 0; j < m1; j++) {
//                Row_sum = Row_sum + arr[i][j];
//            }
//            System.out.println("row " +  (i+1) +  "sum is : " + Row_sum );
//        }

        /// LOGIC: COL_SUM OF MATRIX
//        for(int j=0;j<m1;j++){
//            int Col_sum =0;
//            for(int i=0;i<n1;i++){
//                Col_sum = Col_sum + arr[j][i];
//            }
//            System.out.println("col" +  (j+1) +  "sum is : " + Col_sum);
//        }

        ///  LOGIC : DIGONAL_SUM OF MATRIX(FROM 1ST COL)
//        int Digo_Sum = 0;
//        for(int i=0;i<n1;i++){
//            for(int j=0;j<m1;j++) {
//                if(i==j){
//                    Digo_Sum+= arr[i][j];
//                }
//            }
//            }
//        System.out.println("DIGONAL_SUM OF MATRIX IS : " + " " + Digo_Sum);
//

        ///  LOGIC :  SECONDARY DIGONAL SUM (FROM LAST COL)
//        int Sec_Digo_Sum = 0;
//        for(int i=0;i<n1;i++){
//            for(int j=0;j<m1;j++) {
//                if(i+j == n1-1){
//                    Sec_Digo_Sum+= arr[i][j];
//                }
//            }
//        }
//        System.out.println(" SECONDARY DIGONAL_SUM OF MATRIX IS : " + " " + Sec_Digo_Sum);


        ///  LOGIC : TRANSPOSE OF A MATRIX
//        int transpose [][] = new int [m1][n1];
//           for(int i=0;i<n1;i++){
//               for(int j=0;j<m1;j++){
//                   transpose[j][i] = arr[i][j];
//               }
//           }
//
//           for(int i=0;i<m1;i++){
//               for(int j=0;j<n1;j++){
//                   System.out.print(transpose[i][j] + " ");
//               }
//               System.out.println();
//           }


         ///  LOGIC : MATRIX____ADDITION
//        System.out.println("enter the row no of 2nd matrix");
//        int n2 = sc.nextInt();
//        System.out.println("enter the col nom of 2nd matrux ");
//        int m2 = sc.nextInt();
//        System.out.println("enter the elemnsyt ");
//        int arr1[][] = new int[n2][m2];
//        for (int i = 0; i < n2; i++) {
//            for (int j = 0; j < m2; j++) {
//                arr1[i][j] = sc.nextInt();
//            }
//        }
//        for (int i = 0; i < n2; i++) {
//            for (int j = 0; j < m2; j++) {
//                System.out.print(arr1[i][j] + " ");
//            }
//            System.out.println();
//        }
//        System.out.println();
//
//        int sum[][] = new int[n1][m2];
//        if (n1 != m1 || n2 != m2) {
//            System.out.println("we can not add matrix of different dimensions pls give valid size (same size)");
//        } else {
//            for (int i = 0; i < n1; i++) {
//                for (int j = 0; j < m2; j++) {
//
//                    sum[i][j] = arr[i][j] + arr1[i][j];
//                }
//            }
//            for (int i = 0; i < n1; i++) {
//                for (int j = 0; j < m2; j++) {
//                    System.out.print(sum[i][j] + " ");
//                }
//                System.out.println();
//            }
//
//
//        }


        ///  LOGIC : MATRIX____MULTIPLICATION
//        System.out.println("enter the row no of 2nd matrix");
//        int n2 = sc.nextInt();
//        System.out.println("enter the col nom of 2nd matrux ");
//        int m2 = sc.nextInt();
//        System.out.println("enter the elemnsyt ");
//        int arr1[][] = new int[n2][m2];
//        for (int i = 0; i < n2; i++) {
//            for (int j = 0; j < m2; j++) {
//                arr1[i][j] = sc.nextInt();
//            }
//        }
//        for (int i = 0; i < n2; i++) {
//            for (int j = 0; j < m2; j++) {
//                System.out.print(arr1[i][j] + " ");
//            }
//            System.out.println();
//        }
//        System.out.println();
//
//        int mul[][]= new int[n1][m2];
//        if(m1!=n2){
//            System.out.println("we can not multiply");
//        }
//        else{
//            for(int i=0;i<n1;i++){
//                for(int j=0;j<m2;j++){
//                    mul[i][j]=0;
//                    for(int k=0;k<m1;k++){
//                    mul[i][j]+= arr[i][k]*arr1[k][j];
//                }
//            }
//        }
//            for(int i=0;i<n1;i++){
//                for(int j=0;j<m2;j++) {
//                    System.out.print(mul[i][j] + " ");
//                }
//                System.out.println();
//                }
//    }
//
//        System.out.println("enter the row no of 3rd matrix");
//        int n3 = sc.nextInt();
//        System.out.println("enter the col nom of 3rd matrux ");
//        int m3 = sc.nextInt();
//        System.out.println("enter the elemnsyt ");
//        int arr2[][] = new int[n2][m2];
//        for (int i = 0; i < n3; i++) {
//            for (int j = 0; j < m3; j++) {
//                arr2[i][j] = sc.nextInt();
//            }
//        }
//        for (int i = 0; i < n3; i++) {
//            for (int j = 0; j < m3; j++) {
//                System.out.print(arr2[i][j] + " ");
//            }
//            System.out.println();
//        }
//        System.out.println();
//
//         int finall[][] = new int [n1][m3];
//        if(m2!=n3){
//            System.out.println("can not multiply");
//        }
//        else{
//            for(int i=0;i<n1;i++){
//                for(int j=0;j<m3;j++){
//                    finall[i][j]=0;
//                    for(int k=0;k<m2;k++){
//                        finall[i][j]+= mul[i][k] * arr2[k][j];
//                    }
//
//                }
//            }
//            for(int i=0;i<n1;i++){
//                for(int j=0;j<m3;j++) {
//                    System.out.print(finall[i][j] + " ");
//                }
//                System.out.println();
           //     }

     //   }

        ///  LOGIC: ROTATE_IMAGE(TRANSPOSE + REVERSE) -> LEETCODE 48^******
        int ans [][] = new int[m1][n1];
        for(int i=0;i<n1;i++){
            for(int j=0;j<m1;j++){
                ans[j][i]= arr[i][j];
            }
        }
        int top =0;
        int bottom = ans.length-1;
        for(int i=0;i<n1;i++){
                int temp = ans[i][top];
                ans[i][top] = ans[i][bottom];
                ans[i][bottom] = temp;
            }

        for(int i=0;i<m1;i++){
            for(int j=0;j<n1;j++){
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }





}
}
