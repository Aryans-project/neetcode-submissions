class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder ss=new StringBuilder();
        
        for(char c:s.toCharArray())
        {
            if(Character.isLetterOrDigit())
            {
                ss.append(Character.toLowerCase(c));
            }
        }

        return s.equals(ss.reverse().toString());
    }
}
