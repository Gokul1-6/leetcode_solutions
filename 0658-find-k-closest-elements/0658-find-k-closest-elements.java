
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int start = 0;
        int end = arr.length - 1;

        while (end - start + 1 > k) {

            int leftDiff = Math.abs(arr[start] - x);
            int rightDiff = Math.abs(arr[end] - x);

            if (leftDiff > rightDiff) {
                start++;
            } else {
                end--;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = start; i <= end; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}
