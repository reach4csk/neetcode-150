class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right=nums.length-1;
        
        if (nums[left] > nums[right]) {
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] < nums[0]) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            int pivot = left;
            if (target >= nums[0]) {
                left = 0;
                right = pivot - 1;
            } else {
                left = pivot;
                right = nums.length - 1;
            }

            while (left <= right) {
                int mid = left + (right - left)/2;
                if (target == nums[mid]) {
                    return mid;
                } else if (target > nums[mid]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        } else {
            while (left <= right) {
                int mid = left + (right - left)/2;
                if (target == nums[mid]) {
                    return mid;
                } else if (target > nums[mid]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}
