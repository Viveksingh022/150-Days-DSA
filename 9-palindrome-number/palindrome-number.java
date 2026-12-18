class Solution {
    public boolean isPalindrome(int x) {
         String vivek = String.valueOf(x);
         String rev = new StringBuilder(vivek).reverse().toString();
        if(rev.equals(vivek)) {
            return true;
         }
            return false;

    }
}