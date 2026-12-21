class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        answer[1] = 3;
        int allCount = brown + yellow;
        
        while(true){
            if((brown + yellow) % answer[1] == 0){
                answer[0] = (brown + yellow) / answer[1];
                if((answer[0] - 2) * (answer[1] - 2) == yellow){
                    return answer;
                }
            }
            answer[1]++;
            
        }
        
        //return answer;
    }
}