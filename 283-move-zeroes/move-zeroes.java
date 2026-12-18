class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0;
        
        for(int right = 0; right < nums.length; right++){
            if(nums[right] != 0 && left < nums.length){
                int temps = nums[left];
                nums[left++] = nums[right];
                nums[right] = temps;
            }
            
        }
    }
}