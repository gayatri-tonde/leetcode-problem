class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0;
        int left = 0;
        int count = Integer.MAX_VALUE;

        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            
            while(sum >= target && left < nums.length){
                count = Math.min(count, right - left + 1);
                sum -= nums[left];
                left++;
            }
            
        }
        return count == Integer.MAX_VALUE ? 0 : count;
    }
}