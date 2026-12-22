import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        Hashtable<Character, Integer> map = new Hashtable<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(map.values());
        int n=map.size();
        int result=0;
        while(n>k){
            result+=pq.poll();
            n--;
        }
        return result;
    }
}