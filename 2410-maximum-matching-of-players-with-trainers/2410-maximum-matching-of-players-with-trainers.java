class Solution {
    public int matchPlayersAndTrainers(int[] p, int[] t) {
        Arrays.sort(p);
        Arrays.sort(t);
        int c=0;
        int k=0;
        for(int i=0;i<p.length&& k<t.length;){
            if(p[i]<=t[k]){
                c++;
             k++;   
             i++;
            }
            else k++;
            // if() break;
        }
        return c;
    }
}