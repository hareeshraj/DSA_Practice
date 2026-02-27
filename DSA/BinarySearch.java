package DSA;

public class BinarySearch {
    public static boolean binarySearchRecursive(int[] arr,int target,int low,int high) {
        if(high < low) {
            return false;
        }
        int mid = low + ((high - low) / 2);
        if(arr[mid] == target) {
            return true;
        } else if(target < arr[mid]) {
           return binarySearchRecursive(arr, target, low, mid-1);
        } else {
            return binarySearchRecursive(arr, target, mid+1, high);
        }
    }
    public static int binarySearch(int[] arr,int target){
        int low = 0;
        int high = arr.length - 1;
        while(low<high) {
            int mid = low + (high-low)/2;
            if(arr[mid] == target) {
                return mid;
            } else if(target < arr[mid]) {
                high = mid-1;
            } else {
                low = mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        // Array should be sorted..
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 8;
        boolean result = binarySearchRecursive(arr,target,0,arr.length-1);
        System.out.println(result);
        int ind = binarySearch(arr, 10);
        System.out.println(ind);
    }
}
