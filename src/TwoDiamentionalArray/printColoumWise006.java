package TwoDiamentionalArray;

public class printColoumWise006 {
    public static void main(String[] args) {
        int arr[][]={{23,32,4,2},{2,4,5,6},{54,34,2,34},{32,4,3,543,5}};
                int n=arr.length;
                int m=arr[0].length;
        for (int j= 0; j <n; j++) {
            for (int i = 0; i<m; i++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();


        }
    }
}
