class Solution {
    public char kthCharacter(int k) {
        String word = buildString("a", k);
        return word.charAt(k - 1);
    }

    private String buildString(String current, int k) {
        
        if (current.length() >= k) {
            return current;
        }

       
        StringBuilder nextPart = new StringBuilder();
        for (int i = 0; i < current.length(); i++) {
            char c = current.charAt(i);
            char nextChar = (c == 'z') ? 'a' : (char) (c + 1);
            nextPart.append(nextChar);
        }

       
        return buildString(current + nextPart.toString(), k);
    }
}