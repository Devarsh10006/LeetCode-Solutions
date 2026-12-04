class Solution {
    public int mostWordsFound(String[] sentences) {
        
        int ans = 0;
        for(int i = 0; i < sentences.length; i++)
        {
            int count = sentences[i].split(" ").length;

            if (count > ans) ans = count;
        }

        return ans;
    }
}