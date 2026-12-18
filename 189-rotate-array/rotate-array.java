class Solution {
    public void rotate(int[] nums, int k) {
        k = k% nums.length;
        int i = 0;
        int j = nums.length - 1;
        while(i < j){
            int temps = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temps;
        }
        i = 0 ;
        j = k - 1;
        while(i < j){
            int temps = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temps;
        }
         i = k;
         j = nums.length - 1;
        while(i < j){
            int temps = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temps;
        }
        
        
    }
}