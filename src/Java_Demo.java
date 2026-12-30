public class Java_Demo {

    public static int linearSearch(int nums[], int target) {
        int steps = 0;
        for (int i=0; i<nums.length; i++){
            steps++;
            if (nums[i] == target){
                System.out.println("Steps taken by linear : " + steps);
                return i;
            }
        }
        System.out.println("Steps taken by linear : " + steps);
        return -1;

    }

    public static int binarySearch(int nums[], int target) {
         int steps = 0;
         int left = 0;
         int right = nums.length-1;
         while (left <= right){
             steps++;
             int mid = (left + right)/2;

             if (nums[mid] == target){
                 System.out.println("Steps taken by binary : " + steps);
                 return mid;
             }else if (nums[mid] < target){
                 left = mid + 1;
             }else {
                 right = mid - 1;
             }
         }
        System.out.println("Steps taken by binary : " + steps);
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
