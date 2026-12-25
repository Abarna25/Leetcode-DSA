class Solution {
    public int flipLights(int n, int presses) {
        Set<String> set = new HashSet<>();
        for(int i=0;i<16;i++){
            int b1=(i>>0)&1;
            int b2=(i>>1)&1;
            int b3=(i>>2)&1;
            int b4=(i>>3)&1;
            if(b1+b2+b3+b4>presses || (presses-b1-b2-b3-b4)%2!=0) continue;
            int[] bulbs = new int[n];
            Arrays.fill(bulbs,1);
            for(int j=0;j<n;j++){
                if(b1==1) bulbs[j]^=1;
                if(b2==1 && (j+1)%2==0) bulbs[j]^=1;
                if(b3==1 && (j+1)%2==1) bulbs[j]^=1;
                if(b4==1 && j%3==0) bulbs[j]^=1;
            }
            set.add(Arrays.toString(bulbs));
        }
        return set.size();
    }
}