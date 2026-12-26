class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            if(on[bulbs.get(i)]==false){
                on[bulbs.get(i)]=true;
            }else{
                on[bulbs.get(i)]=false;
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<on.length;i++){
            if(on[i]==true){
                result.add(i);
            }
        }
        return result;
    }
}