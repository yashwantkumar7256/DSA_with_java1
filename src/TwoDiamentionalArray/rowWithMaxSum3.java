package TwoDiamentionalArray;

public class rowWithMaxSum3 {
    public static void main(String[] args) {
        int arr[][]={{1,2,3},{23,56,11},{7,6,2},{4,8,3}};

        int row=-1;
        int maxSum=0;
        for (int i = 0; i < arr.length; i++) {
            int sum=0;
            for (int j = 0; j <arr[0].length ; j++) {
                sum +=arr[i][j];

            }
            if (sum>maxSum){
                maxSum=sum;
                row=i;
            }

        }
        System.out.println(maxSum);
        System.out.println(row);

    }
}
