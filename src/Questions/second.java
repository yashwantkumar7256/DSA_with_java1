package Questions;

public class second {
    //Check the array is sorted
    public static void main(String[] args) {
        int  []arr ={1,2,4,5,6,7,0,11};
        for(int i=0;i<arr.length-1;i++){
         if(arr[i]>arr[i+1]){
             System.out.println("array is not sorted");
             return;
         }

        }
        System.out.println("sorted");
    }

}
