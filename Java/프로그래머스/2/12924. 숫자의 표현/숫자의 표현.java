class Solution {
    public int solution(int n) {
        int answer = 0;
        int l = 1;
        int r = 1;
        int value = 1;
        while(r <= n){
            if(value > n){
                value -= l;
                l++;
            }else if(value < n){
                r++;
                value += r;
            }else{
                r++;
                value += r;
                answer++;
            }
        }
        return answer;
    }
}