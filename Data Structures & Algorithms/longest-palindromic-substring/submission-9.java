class Solution {
    public String longestPalindrome(String s) {
        String ans = "";
        int maxLen = 0;
        for(int i = 0 ; i < s.length(); i++){
            int right = i;
            int left = i;

            while(right < s.length() && left >= 0 && s.charAt(left) == s.charAt(right)){
                int currLen = right-left+1;
                if(currLen > maxLen){
                    maxLen = currLen;
                    ans = s.substring(left, right+1);
                }
                right++;
                left--;
            }

            int left1 = i;
            int right1 = i+1;

            while(right1 < s.length() && left1 >= 0 && s.charAt(left1) == s.charAt(right1)){
                int currLen = right1-left1+1;
                if(currLen > maxLen){
                    maxLen = currLen;
                    ans = s.substring(left1, right1+1);
                }
                
                right1++;
                left1--;
            }
        }
        return ans;
    }
}
