public class Java_Demo {

    public static int linearSearch(int nums[], int target) {
        for (int i=0; i<nums.length; i++){
            if (nums[i] == target){
                return i;
            }
        }
        return -1;

    }

    public static int binarySearch(int nums[], int target) {
         int left = 0;
         int right = nums.length-1;
         while (left <= right){
             int mid = (left + right)/2;

             if (nums[mid] == target){
                 return mid;
             }else if (nums[mid] < target){
                 left = mid + 1;
             }else {
                 right = mid - 1;
             }
         }
        return -1;

    }



    public static void main(String[] args) {
        int nums[] = {2, 3, 4, 11, 44};
        int target = 3;


//        int result = Java_Demo.linearSearch(nums, target);
        int result = Java_Demo.binarySearch(nums, target);
        if (result != -1) {
            System.out.println("Element found at Index :" + result);
        }else {
            System.out.println("Element not found");
        }

    }
}
