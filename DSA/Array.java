import java.util.Arrays;
public class Array {
	static void reverse(int[] nums,int start,int end) {
        int temp;
        while(start<end) {
            temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        // int[] nums = new int[]{1,2,3,4,5,6,7};
		int[] nums = new int[]{1};
		System.out.println(Arrays.toString(nums));
		int k = 4;
		k = k % nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
		System.out.print(Arrays.toString(nums));
		// for(int i:nums) {
		// }
	    // int i = arr.length-1;
        // int startPos = 1;
	    // while(i > startPos) {
	    //     arr[i] = arr[i-1];
	    //     i--;
	    //     System.out.println(Arrays.toString(arr));
	    // }
    }
}
