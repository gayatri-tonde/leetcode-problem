class Solution {
    public int maxVowels(String s, int k) {
        int sum = 0;

        String vowel = "aeiou";

        for (int i = 0; i < k; i++) {
            char ch = s.charAt(i);
            if (vowel.indexOf(ch) > -1) {
                sum++;
            }
        }

        int maxSum = sum;

        for (int i = k; i < s.length(); i++) {
            char ch = s.charAt(i - k);
            if (vowel.indexOf(ch) > -1) {
                sum--;
            }

            ch = s.charAt(i);
            if (vowel.indexOf(ch) > -1) {
                sum++;
            }

            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}