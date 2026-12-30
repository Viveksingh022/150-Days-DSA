class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        
        int start = 0;
        int end = nums.length - 1; 
        long totalmove = 0;

        while(start < end) {
            totalmove += (long) nums[end] - nums[start];
            start++;
            end--;
        }
        return (int) totalmove;
    }
}