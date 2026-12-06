package TwoDiamentionalArray;

public class maxINRow {
    public static void main(String[] args) {

        //Ques: Find the row with maximum sum

        int arr[][]={{1,2,3},{23,56,11},{7,6,2},{4,8,3}};


        for (int i = 0; i < arr.length; i++) {
            int max=-1;
            for (int j = 0; j < arr[0].length; j++) {
             if(max<arr[i][j]){
                 max=arr[i][j];
             }

            }


            System.out.print(max);
//            System.out.println(i);
        }

    }
}
