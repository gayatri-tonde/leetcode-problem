class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] num = {-1,-1};
        int start = 0;
        int end = numbers.length - 1;
        while (start < end) {
            if (numbers[start] + numbers[end] == target) {
                num[0] = start + 1;
                num[1] = end + 1;
                return num;
            }

            else if (numbers[start] + numbers[end] >= target) {
                end--;
            }

            else {
                start++;
            }
        }
        return num;
    }
}