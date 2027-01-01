import java.util.Arrays;

class Solution {
    public int solution(int[] arr) {
        int answer = 1;
        for(int i = 0; i < arr.length; i++){
            answer = lcm(answer, arr[i]);
        }
        
        return answer;
    }
    private int gcd(int a, int b){
        while(b != 0){
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
    private int lcm(int a, int b){
        return a / gcd(a,b) * b; 
    }
}