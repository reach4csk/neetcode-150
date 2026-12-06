class Solution {
    public int search(int[] nums, int target) {
        return binarySearch(0, nums.length-1, target, nums);
    }

    public int binarySearch(int l, int r, int target, int[] nums) {
        if (l > r) {
            return -1;
        }
        int m = r - l / 2;
        if (nums[m] == target) {
            return m;
        }
        return (nums[m] < target) ?
        binarySearch(m + 1, r, target, nums) :
        binarySearch(l, m-1, target, nums);
    }
}
