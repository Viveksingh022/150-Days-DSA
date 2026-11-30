class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        List<Integer> ans = new ArrayList<>();

        for (int size = arr.length; size > 1; size--) {
            int maxIndex = 0;

            for (int i = 0; i < size; i++) {
                if (arr[i] > arr[maxIndex]) {
                    maxIndex = i;
                }
            }

            if (maxIndex == size - 1) continue;

            reverse(arr, maxIndex + 1);
            ans.add(maxIndex + 1);

            reverse(arr, size);
            ans.add(size);
        }

        return ans;
    }

    public void reverse(int[] arr, int k) {
        int left = 0;
        int right = k - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}