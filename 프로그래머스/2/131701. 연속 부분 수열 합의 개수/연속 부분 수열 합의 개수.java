import java.util.Set;
import java.util.HashSet;

class Solution {
    public int solution(int[] elements) {

        Set<Integer> set = new HashSet<>();
        for(int i = 1; i < elements.length; i++){
            for(int j = 0; j < elements.length; j++){
                int sum = 0;
                int index = j;
                for(int k = 0; k < i; k++){
                    sum += elements[index++];
                    if(index >= elements.length){
                        index = 0;
                    }
                }
                set.add(sum);
            }
        }
        return set.size() + 1;
    }
}