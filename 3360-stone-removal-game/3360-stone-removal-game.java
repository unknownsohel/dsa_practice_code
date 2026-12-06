class Solution {
    public boolean canAliceWin(int n) {
        int k=0;
        while(n-(10-k)>=0){
            n-=(10-k);
            k++;
        }
        if(k%2==0){
            return false;
        }
        return true;
    }
}