import java.util.List;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.ArrayList;
public class FixedWindow {
    // Max sum of size k
    static int maxSumKSize(int[] nums,int k) {
        int l=0,r=0,maxSum=0,sum=0;
        while(r<k) {
            sum += nums[r];
            r++;
        }
        maxSum = Math.max(maxSum,sum);
        while(r<nums.length) {
            sum = sum - nums[l];
            sum = sum + nums[r];
            maxSum = Math.max(maxSum,sum);
            l++;
            r++;
        }
        return maxSum;
    }
    static List<Integer> firstNegativeInWindow(int[] nums,int k)  {
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        int l=0,r=0;
        while(r<k){
            if(nums[r] < 0) queue.add(r);
            r++;
        }
        if(!queue.isEmpty()) {
                result.add(nums[queue.peek()]);
        } else {
            result.add(0);
        }
        
        while(r<nums.length) {
            if(queue.peek() == l) queue.poll();
            l++;
            if(nums[r] < 0) queue.add(r);
            r++;
            if(!queue.isEmpty()) {
                result.add(nums[queue.peek()]);
            } else {
                result.add(0);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = {2,3,1,6,3,7};
        int[] nums1 = {12,-1,-7,-8,-15,30,16,28};
        System.out.println(firstNegativeInWindow(nums1, 3));
        // System.out.println(maxSumKSize(nums, 2));
    }
}
