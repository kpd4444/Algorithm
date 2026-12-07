class Solution {
    public String solution(String s) {
        String[] split = s.split(" ", -1);
        StringBuilder sb = new StringBuilder();
        
        for(int i = 0; i < split.length; i++){
            String word = split[i];
            if(word.isBlank() && i == split.length - 1){
                break;
            }
            if(word.isBlank()){
                sb.append(" ");
                continue;
            }
            
            String first = word.substring(0, 1);
            String second = word.substring(1, word.length());
            
            sb.append(first.toUpperCase());
            sb.append(second.toLowerCase());
            if(i == split.length - 1){
                break;
            }
            
            sb.append(" ");
        }
        
        return sb.toString();
    }
}