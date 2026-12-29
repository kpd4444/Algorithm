import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

class Solution {
    public int solution(int k, int[] tangerine) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int t : tangerine){
            map.put(t, map.getOrDefault(t, 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for(int value : map.values()){
            list.add(value);
        }
        list.sort(Comparator.reverseOrder());
    
        int count = 0;
        for(int i : list){
            if(k - i > 0){
                k = k - i;
                count++;
            }
            else{
                count++;
                break;
            }
        }
        return count;
    }
}