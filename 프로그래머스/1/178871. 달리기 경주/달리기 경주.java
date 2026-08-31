import java.util.*;

class Solution {
    public String[] solution(String[] players, String[] callings) {
        String[] answer = players;
        Map<String,Integer> map = new HashMap<>();
        
        for(int i=0;i<answer.length;i++)
            map.put(answer[i],i);
        
        for(int i=0;i<callings.length;i++){
            int n = map.get(callings[i]);
            map.put(answer[n], n-1);
            map.put(answer[n-1], n);
            
            String temp = answer[n];
            answer[n] = answer[n-1];
            answer[n-1] = temp;
        }
        return answer;
    }
}