package Questions;

public class reverseArray {
    public static void main(String[] args) {
        int swaip;
        int [] arr={1,3,4,3,54,65,5,2};
       int j=arr.length-1;
        for (int i = 0; i < arr.length/2; i++) {
            swaip=arr[i];
            arr[i]=arr[j];
            arr[j]=swaip;
            j--;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
