class Solution {

    int k = 0;
    Queue<Integer> queue = new PriorityQueue<>();
    public int findKthLargest(int[] nums, int k) {
        this.k = k;
        for(int n : nums) {
            queue.offer(n);
        }

        while(queue.size() > k) {
            queue.poll();
        }

        return queue.peek();
    }
}
