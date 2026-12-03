
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character, Integer> sMap = new HashMap<>();
        for(char c:s.toCharArray()){
            if(sMap.containsKey(c)){
                sMap.put(c, sMap.get(c) + 1);

            }else{
                sMap.put(c,1);
            }
            }
        for(char c1:t.toCharArray()){
            if(sMap.containsKey(c1)){
                if (sMap.containsKey(c1) && sMap.get(c1) > 0){
                sMap.put(c1,sMap.get(c1)-1);
                }else{
                    return false;
                }
            }else{
                return false;
            }
        }
            
        
        return true;
    }
}
