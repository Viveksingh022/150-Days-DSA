class Solution {
    public int secondHighest(String s) {
        int highest = -1;
        int secondHighest = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                int digit = c - '0'; 
                
                if (digit > highest) {
                    secondHighest = highest;
                    highest = digit;
                } 
                else if (digit < highest && digit > secondHighest) {
                    secondHighest = digit;
                }
            }
        }
        return secondHighest;
    }
}