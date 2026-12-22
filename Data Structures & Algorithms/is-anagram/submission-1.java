class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> mp=new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }
        for(int j=0;j<t.length();j++){
            char z=t.charAt(j);
            if(mp.get(z)!=null && mp.get(z)>0){
                mp.put(z, mp.get(z) - 1);
            }
            else{
                return false;
            }
        }
        
        return true;
    }
    
}
