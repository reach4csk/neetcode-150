class Solution {
    Queue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());
    public int lastStoneWeight(int[] stones) {
        for (int n : stones) {
            queue.offer(n);
        }

        int i = 0;
        while (queue.size() > 1) {
            int x = queue.poll();
            int y = queue.poll();
            int res = x - y;
            if (res != 0) {
                queue.offer(x - y);
            }
        }
        return queue.isEmpty()? 0 : queue.peek();
    }
}
