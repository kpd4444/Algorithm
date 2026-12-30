import java.util.Arrays;

class Solution {
    public int solution(int[] people, int limit) {
        int l = 0;
        int r = people.length - 1;
        
        Arrays.sort(people);
        
        int answer = 0;
        
        while(l < r){
            int remain = limit - people[l];
            if(remain < people[r]){
                r--;
            }
            else if(remain >= people[r]){
                l++;
                r--;
            }
            answer++;
        }
        if(l == r){
            answer++;
        }
        
        return answer;
    }
}