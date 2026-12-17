class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);

        int target = skill[0] + skill[skill.length - 1];
        long ans = 0;

        int left = 0;
        int right = skill.length - 1;

        while (left < right) {
            if (skill[left] + skill[right] != target) {
                return -1;
            }

            ans += (long) skill[left] * skill[right];

            left++;
            right--;
        }

        return ans;
    }
}