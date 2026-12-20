class Solution {
    public boolean isValid(String s) {
        Deque<Character> cstack = new ArrayDeque<>();
        Map<Character, Character> cmap = new HashMap<>();
        cmap.put(')', '(');
        cmap.put('}', '{');
        cmap.put(']', '[');

        char[] carr = s.toCharArray();
        for(char ch : carr) {
            if (cmap.containsKey(ch)) {
                if (cstack.isEmpty() || cstack.peek() != cmap.get(ch)) {
                    return false;
                }
                cstack.pop();
            } else {
                cstack.push(ch);
            }
        }
        return cstack.isEmpty();
    }
}
