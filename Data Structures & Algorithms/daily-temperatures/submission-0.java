class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] newArray = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<Integer>();
        int i = 0;
        while (i < temperatures.length) {
            int val = temperatures[i];
            while(!stack.isEmpty()) {
                int peek = stack.peek();
                if (temperatures[peek] < val) {
                    newArray[peek] = i - peek;
                    stack.pop();
                } else {
                    break;
                }
            }
            stack.push(i);
            i++;
        }
        return newArray;
    }
}
