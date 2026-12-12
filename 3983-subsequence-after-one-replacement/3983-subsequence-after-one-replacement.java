class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n + 1];
        left[0] = -1;
        int j = 0;
        for (int i = 0; i < n; i++) 
        {
            while (j < m && t.charAt(j) != s.charAt(i)) 
            {
                j++;
            }

            left[i + 1] = j;
            if (j < m) { j++; }
        }

        int[] right = new int[n + 1];
        right[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) 
        {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) 
            {
                j--;
            }

            right[i] = j;
            if (j >= 0) { j--; }
        }

        for (int i = 0; i < n; i++) 
        {
            if (right[i + 1] - left[i] >= 2) 
            {
                return true;
            }
        }
        return false;
    }
}