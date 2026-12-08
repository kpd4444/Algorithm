class Solution {
    public int[] solution(String s) {
        int[] answer = new int[2];
        
        while(!s.equals("1")){
            
            answer[1] += getZeroCount(s);
            s = compress(s);
            answer[0]++;
        }
        
        return answer;
    }
    private String compress(String s){
        StringBuilder sb = new StringBuilder();
        
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '1'){
                sb.append(1);
            }
        }
        return Integer.toBinaryString(sb.length());
    }
    
    private int getZeroCount(String s){
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '0'){
                count++;
            }
        }
        return count;
    }
}