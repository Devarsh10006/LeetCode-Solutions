class Solution {
    public int monkeyMove(int n) {
        
        long MOD = 1000000007;

        long ans = 1;
        long base = 2;

        int power = n;

        while (power > 0) 
        {

            if ((power & 1) == 1) 
            {
                ans = (ans * base) % MOD;
            }

            base = (base * base) % MOD;
            power >>= 1;
        }

        return (int)((ans - 2 + MOD) % MOD);
    }
}