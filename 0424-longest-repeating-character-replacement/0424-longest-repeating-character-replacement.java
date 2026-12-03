class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int max_freq = 0;
        int left = 0;
        int max_win = 0;

        for(int right = 0; right < s.length(); right++){
            freq[s.charAt(right) - 'A']++;
            max_freq = Math.max(max_freq, freq[s.charAt(right) - 'A']);

            int win_len = right - left + 1;

            if(win_len - max_freq > k){
                freq[s.charAt(left) - 'A']--;
                left++;
                win_len = right - left + 1;
            }
            max_win = Math.max(max_win, win_len);
        }

        return max_win;
    }
}