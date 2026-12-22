class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char c:s.toCharArray()) freq[c-'a']++;
        int count=0;
        for(int f:freq) if(f>0) count++;
        if(count<=k) return 0;
        Arrays.sort(freq);
        int ans=0;
        for(int i=0;i<26&&count>k;i++) {
            if(freq[i]>0) {
                ans+=freq[i];
                count--;
            }
        }
        return ans;
    }
}