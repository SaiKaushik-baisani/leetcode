import java.util.*;

class Solution {
    public int longestOnes(int[] nums, int k) {
        
        int count = 0;
        int max = 0;
        int left = 0;
        int right = 0;
        while(right != nums.length){
            if(nums[right] == 0){
                if(count == k){
                    while(nums[left] == 1){
                        left++;
                    }
                    left++;
                    
                }
                else{
                    count++;
                }
            }

            max = Math.max(max,right-left+1);
            right++;
        }
        return max;
    }
}