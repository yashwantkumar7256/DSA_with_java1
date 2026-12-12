package Questions;

public class FindMaxInArray {
    public static void main(String[] args) {
        int arr []={1,2,4,5,6,3,56,33,12};
int max=0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i]>max){
                max=arr[i];

            }

        }
        System.out.println(max);
    }
}
