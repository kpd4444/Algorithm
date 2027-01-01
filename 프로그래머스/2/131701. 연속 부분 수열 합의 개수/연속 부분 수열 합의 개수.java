import java.util.Set;
import java.util.HashSet;

class Solution {
    public int solution(int[] elements) {
        int n = elements.length;
        Set<Integer> set = new HashSet<>();
        
        for(int start = 0; start < n; start++){
            int sum = 0;
            for(int len = 0; len < n - 1; len++){
                sum += elements[(start + len) % n];
                set.add(sum);
            }
        }
        
        return set.size() + 1;
    }
}