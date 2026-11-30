class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();
        solve(num, target, 0, "", 0, 0, ans);
        return ans;
    }

    public void solve(String num, int target, int index, String path,
                      long value, long prev, List<String> ans) {

        if (index == num.length()) {
            if (value == target) {
                ans.add(path);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {
            if (i > index && num.charAt(index) == '0') break;

            String str = num.substring(index, i + 1);
            long curr = Long.parseLong(str);

            if (index == 0) {
                solve(num, target, i + 1, str, curr, curr, ans);
            } else {
                solve(num, target, i + 1, path + "+" + str,
                      value + curr, curr, ans);

                solve(num, target, i + 1, path + "-" + str,
                      value - curr, -curr, ans);

                solve(num, target, i + 1, path + "*" + str,
                      value - prev + prev * curr, prev * curr, ans);
            }
        }
    }
}