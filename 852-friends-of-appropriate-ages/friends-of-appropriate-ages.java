class Solution {
    public int numFriendRequests(int[] ages) {
        int res = 0;

        int[] numInAge = new int[121];
        int[] sumInAge = new int[121];

        // Count people of each age
        for (int age : ages) {
            numInAge[age]++;
        }

        // Prefix sum
        for (int i = 1; i <= 120; i++) {
            sumInAge[i] = numInAge[i] + sumInAge[i - 1];
        }

        // Calculate friend requests
        for (int age = 15; age <= 120; age++) {
            if (numInAge[age] == 0) {
                continue;
            }

            int count = sumInAge[age] - sumInAge[age / 2 + 7];

            res += count * numInAge[age] - numInAge[age];
        }

        return res;
    }
}