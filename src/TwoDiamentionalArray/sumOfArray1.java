package TwoDiamentionalArray;

import java.util.Scanner;

public class sumOfArray1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int arr [][]=new int [2][2];
        for (int i = 0; i <arr.length ; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j]=sc.nextInt();

            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
               sum +=arr[i][j];

            }

        }
        System.out.println(sum);
    }
}
