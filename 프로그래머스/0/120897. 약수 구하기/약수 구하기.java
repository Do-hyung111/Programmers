import java.util.Vector;

class Solution {
    public int[] solution(int n) {
        Vector<Integer> v = new Vector<>();
        for(int i=1;i<=n;i++){
            if(n%i==0)
                v.add(i);
        }
        int[] answer = new int[v.size()];
        for(int i=0;i<v.size();i++)
            answer[i] = v.get(i);
        return answer;
    }
}