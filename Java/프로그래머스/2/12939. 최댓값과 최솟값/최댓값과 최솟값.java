import java.util.Arrays;

class Solution {
    public String solution(String s) {
        String[] split = s.split(" ");
        int n = split.length;
        int[] array = new int[n];
        for(int i = 0; i < n; i++){
            array[i] = Integer.parseInt(split[i]);
        }
        int max = Arrays.stream(array).max().getAsInt();
        int min = Arrays.stream(array).min().getAsInt();
        
        
        return min + " " + max;
    }
}