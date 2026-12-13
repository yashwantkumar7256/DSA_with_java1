package Questions;

public class findTheNumInArray {
    public static void main(String[] args) {
        int [] arr= {1,4,5,6,12,45,66};
        int low=0;
        int high=arr.length-1;
        int target=12;

        while (low <=high){
            int mid=low +(high-low)/2;
            if (arr[mid] ==target) {
                System.out.println("target hited"+mid);
                return;

            } else if (arr[mid]<target) {
                low=mid+1;
            }else {
                high=mid-1;
            }
        }
        System.out.println("target not found");
    }
}
