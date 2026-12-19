class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        for(int left = 0; left < k; left++){
            sum += cardPoints[left];
        }
        if(k == cardPoints.length) return sum;
        int maxSum = sum;

        for(int right = 0; right < k; right++){
            sum += cardPoints[cardPoints.length - right - 1] - cardPoints[k - right - 1];
            maxSum = Math.max(sum,maxSum);
        }

        return maxSum;
    }
}