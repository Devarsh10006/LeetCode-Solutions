class Solution {
    public int numDifferentIntegers(String word) {
        
        Set<String> set = new HashSet<>();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < word.length(); i++) 
        {
            char ch = word.charAt(i);

            if (Character.isDigit(ch)) { sb.append(ch); }
            else {
                if (sb.length() > 0) 
                {
                    String num = sb.toString();

                    num = num.replaceFirst("^0+(?!$)", "");

                    set.add(num);
                    sb.setLength(0);
                }
            }
        }

        if (sb.length() > 0) 
        {
            String num = sb.toString();
            num = num.replaceFirst("^0+(?!$)", "");
            set.add(num);
        }

        return set.size();
    }
}