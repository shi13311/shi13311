class Solution {
    public long sumScores(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int[] z = new int[n];
        
        int l = 0, r = 0;
        long total = n; // s_n (full string) ka score hamesha n hota hai
        
        for (int i = 1; i < n; i++) {
            // Agar i current Z-box [l, r] ke andar hai
            if (i <= r) {
                z[i] = Math.min(r - i + 1, z[i - l]);
            }
            // Characters match karte jao
            while (i + z[i] < n && arr[z[i]] == arr[i + z[i]]) {
                z[i]++;
            }
            // Z-box [l, r] update karo agar naya match right boundary se aage jaye
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
            total += z[i];
        }
        
        return total;
    }
}