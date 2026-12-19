class Solution {
    public int majorityElement(int[] nums) {
        int left = 0;
        int n = nums.length;
        while(left < n ){
            int right = left + 1;
            int counter = 1;
            while(right < n){
                if(nums[left] == nums[right]){
                    counter++;
                }
                right++;
            }
            if(counter > n/2){
                    return nums[left];
                }
            left++;
        }
        return 0;
    }
}