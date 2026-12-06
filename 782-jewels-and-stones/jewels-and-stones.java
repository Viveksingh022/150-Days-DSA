class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for (int i=0; i<jewels.length(); i++){
            count=count+countStones(jewels.charAt(i), stones);
        }
        return count;
    }

    public int countStones(char c, String stones){
        int count=0;
        for (int i=0; i< stones.length(); i++){
            if (c == stones.charAt(i)){
                count++;
            }
        }
        return count;
    }
}