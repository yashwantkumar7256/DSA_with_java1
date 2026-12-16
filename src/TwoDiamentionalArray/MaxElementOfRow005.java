package TwoDiamentionalArray;

public class MaxElementOfRow005 {
    public static void main(String[] args) {
        int arr[][]={{23,32,4,2},{2,4,5,6},{54,34,2,34},{32,4,3,543,5}};

        for (int i = 0; i < arr.length ; i++) {
            int max=Integer.MIN_VALUE;

            for (int j = 0; j < arr[0].length; j++) {
                   if (arr[i][j] > max){
                      max=arr[i][j];
                   }
            }
            System.out.println(max+" "+i);
        }
    }
}
