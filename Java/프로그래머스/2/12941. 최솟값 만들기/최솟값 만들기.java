import java.util.Arrays;
import java.util.Deque;
import java.util.ArrayDeque;

class Solution{
    public int solution(int []A, int []B){
        Arrays.sort(A);
        Arrays.sort(B);
        Deque<Integer> dequeA = new ArrayDeque<>();
        Deque<Integer> dequeB = new ArrayDeque<>();
        
        int n = A.length;
        
        for(int i = 0; i < n; i++){
            dequeA.addLast(A[i]);
            dequeB.addLast(B[i]);
        }
        int sum = 0;
        for(int i = 0; i < n; i++){
            if(dequeA.peekLast() <= dequeB.peekLast()){
                sum += dequeA.removeFirst() * dequeB.removeLast();
            }
            else{
                sum += dequeA.removeLast() * dequeB.removeFirst();
            }
        }
        
        return sum;
    }
}