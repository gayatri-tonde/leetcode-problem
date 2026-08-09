class Solution {
    public int compress(char[] chars) {
        int i = 0 ;
        int j;
        int k = 0;
       while( i < chars.length){
            j = 1;
            while((i + j) < chars.length && chars[i] == chars[i + j] ){
                j++;
            }
            chars[k++] = chars[i];
            if(j > 1){
                String count = String.valueOf(j);
                for(int a = 0 ; a < count.length(); a++){
                    chars[k++] = count.charAt(a);
                }
            }
            i += j;
        }
        return k;
    }
}