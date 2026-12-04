import java.util.Set;
import java.util.HashSet;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        int answer = 0;
        StringBuilder sb = new StringBuilder(message);
        
        for(int[] sp : spoiler_ranges){
            for(int i = sp[0]; i <= sp[1]; i++){
                if(message.charAt(i) != ' '){
                    sb.setCharAt(i, '*');
                }
            }
        }
        String secret = sb.toString();
    
        String[] original = message.split(" ");
        String[] hidden = secret.split(" ");
        
        Set<String> set = new HashSet<>();
        
        for(int i = 0; i < original.length; i++){
            if(!hidden[i].contains("*")){
                set.add(original[i]);
            }
            
        }
        
        for(int i = 0; i < hidden.length; i++){
            if(hidden[i].contains("*")){
                String word = original[i];
                if(set.contains(word)){
                    continue;
                }
                set.add(word);
                answer++;
            }
        }
        
        return answer;
    }
}