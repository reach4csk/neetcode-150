class Solution {
    public int trap(int[] height) {
        int len = height.length;
        int left = 0, right = len - 1, leftMax = height[left], rightMax = height[right];
        int result = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                result = result + (leftMax - height[left]);
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                result = result + (rightMax - height[right]);
            }
        }
        return result;
    }
}
