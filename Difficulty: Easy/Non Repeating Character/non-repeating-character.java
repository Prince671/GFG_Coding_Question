class Solution {
    public char nonRepeatingChar(String s) {
        int[] arr = new int[26];

        // Step 1: Count character frequencies
        for (char ch : s.toCharArray()) {
            arr[ch - 'a']++;
        }

        // Step 2: Find the first non-repeating character
        for (char ch : s.toCharArray()) {
            if (arr[ch - 'a'] == 1) {
                return ch;
            }
        }

        return '$';
    }
}