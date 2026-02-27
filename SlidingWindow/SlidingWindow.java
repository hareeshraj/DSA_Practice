// Constant size window...

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class SlidingWindow {
    static int maxSlide(int[] nums,int k) {
        int sum = 0;
        int maxSum= 0;
        int i=0,j=0;
        for(;j<k;j++) {
            sum += nums[j];
        }
        
        maxSum = sum;
        while(j<nums.length) {
            if(sum>maxSum) {
                maxSum = sum;
            }
            sum -= nums[i++];
            sum += nums[j++];
        }
        if(sum>maxSum) {
            maxSum = sum;
        }
        return maxSum;
    }
    static int maxSubArray(int[] nums,int target) {
        int sum =0;
        int maxSum =0;
        int maxLen = 0;
        for(int i=0;i<nums.length;i++) {
            for(int j=i;j<nums.length;j++) {
                System.out.println(Arrays.toString(Arrays.copyOfRange(nums, i, j+1)));
                sum += nums[j];
                if( sum <= target && maxLen < j-i) {
                    maxLen = j-i;
                }
                System.out.println("sum: "+sum);
            }
            sum =0;
        }
        return maxLen+1;
    }
    // Better
    static int maxLenSubArrayTwoPoninters(int[] nums, int k) {
        int l=0,r=0,maxLen = 0;
        int currSum = 0;
        while(l<nums.length && r<nums.length) {
            currSum += nums[r];
            // if(currSum > k) {
            while(currSum > k){
                currSum -= nums[l];
                l++;
                System.out.println("shrinking::"+Arrays.toString(Arrays.copyOfRange(nums, l, r+1)));
            }
            System.out.println("l:"+l+"r:"+r);
            if(currSum <= k)
                maxLen = Math.max(r-l+1,maxLen);
            System.out.println(Arrays.toString(Arrays.copyOfRange(nums, l, r+1)));
            r++;
        }
        return maxLen;
    }
    // optimal
    // dont shrink the subarray maintain with max Len
    static int maxPointsObtainFromCard(int[] nums,int k) {
        System.out.println(Arrays.toString(nums));
        int l=0,r=nums.length-1;
        int maxSum=0;
        int sum =0;
        for(;l<k;l++) {
            sum += nums[l];
        }
        maxSum = sum;
        l--;
        System.out.println("l:1:"+l);
        while(r >= nums.length-k) {
            sum -= nums[l--];
            sum += nums[r--];
            System.out.println("l:2:"+l);
            System.out.println("r::"+r);
            System.out.println("sum:"+sum);
            maxSum = Math.max(maxSum,sum);
        }
        return maxSum;
    }
    static int longestNonRepeatingSubstring(String str) {
        int l=0,r=0,maxLen=0;
        int val;
        int[] hTable = new int[26];
        while(r<str.length()){
            hTable[str.charAt(r)-'a']++;
            val = hTable[str.charAt(r)-'a'];
            if(val>1) {
                while(str.charAt(l) != str.charAt(r)) {
                    hTable[str.charAt(l)-'a']--;
                    l++;
                }
                hTable[str.charAt(l)-'a']--;
                l++;
            }
            maxLen = Math.max(maxLen,r-l+1);
            r++;
        }
        return maxLen;
    }
    // can flip max k zeros
    static int maxConsecutiveOnes(int[] nums,int k) {
        int l=0,r=0,maxLen=0;
        int zeros =0;
        while(r<nums.length) {
            if(nums[r] == 0) {
                zeros++;
            }
            while(zeros > k) {
                // while(zeros > k) {
                    if(nums[l] ==0) --zeros;
                    l++;
                // }
            }
            maxLen = Math.max(maxLen,r-l+1);
            r++;
        }
        return maxLen;
    }
    static int fruitIntoBaskets(int[] fruits) {
        int l=0,r=0,maxLen =0;
        Map<Integer,Integer> HMap = new HashMap<>();
        while(r<fruits.length) {
            if(!HMap.containsKey(fruits[r])) {
                HMap.put(fruits[r],1);
            } else {
                HMap.put(fruits[r],HMap.get(fruits[r])+1);
            }
            if(HMap.size() > 2) {
                if(HMap.get(fruits[l]) > 1) {
                    HMap.put(fruits[l],HMap.get(fruits[l])-1);
                    l++;
                } else {
                    HMap.remove(fruits[l]);
                    l++;
                }
            }
            maxLen = Math.max(r-l+1,maxLen);
            r++;
        }
        return maxLen;
    }
    static int longestSubStringWithKDistinctChar(String str,int k) {
        int r=0,l=0,maxLen =0;
        Map<Character,Integer> map = new HashMap<>();
        while(r<str.length()) {
            if(!map.containsKey(str.charAt(r))) {
                map.put(str.charAt(r),1);
            } else {
                map.put(str.charAt(r),map.get(str.charAt(r))+1);
            }
            while(map.size() > k) {
                if(map.get(str.charAt(l))>1) {
                    map.put(str.charAt(l),map.get(str.charAt(l))+1);
                    l++;
                } else {
                    map.remove(str.charAt(l));
                    l++;
                }
            }
            maxLen = Math.max(r-l+1,maxLen);
            r++;
        }
        return maxLen;
    }
    // [1,0,1,0,1] , goal = 2
    static int binarySubarrayHelper(int[] nums,int goal) {
        int l=0,r=0,count=0;
        int sum=0;
        while(r<nums.length) {
            sum += nums[r];
            while(sum > goal) {
                sum -= nums[l];
                l++;
            }
            System.out.println("l:"+l+"r:"+r);
            for(int i=l;i<=r;i++) {
                System.out.print("[");
                for(int j=i;j<=r;j++) {
                    System.out.print(nums[j] + " ");
                }
                System.out.print("]");
                System.out.println();
            }
            count += r-l+1;
            r++;
        }
        return count;
    }
    static int binarySubarraysWithSum(int[] nums,int goal) {
        return binarySubarrayHelper(nums,goal) - binarySubarrayHelper(nums, goal-1);
    }
    public static void main(String[] args) {
        // int[] nums=new int[]{1,2,3,4,5};
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the k value: ");
        // int k = sc.nextInt();
        // sc.close();
        // System.out.println("Max. Window Sum: "+ maxSlide(nums,k));
        // int[] nums=new int[]{1,2,3,4,5};
        // int[] nums=new int[]{2,5,1,17,10,80};
        // System.out.println(maxLenSubArrayTwoPoninters(nums, 16));
        // System.out.println(maxPointsObtainFromCard(nums,3));
        String str = "harefiehara";
        String str1 = "hareeeeee";
        String str2 = "eeeeeefrd";
        String str3 = "eeee";
        // System.out.println("MaxLength::"+longestNonRepeatingSubstring(str2));
        //  int[] nums=new int[]{1,1,1,0,0,0,1,1,1,1,0};
        // System.out.println(maxConsecutiveOnes(nums, 2));
        String test = "aaaaaaaaaaaa";
        // System.out.println(longestSubStringWithKDistinctChar(test, 2));
        int[] nums = {1,0,1,0,1};
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        // list.forEach(null);
        System.out.println(binarySubarraysWithSum(nums,2));

    }
}
