class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,ArrayList<String>> mp=new HashMap<>();
        char[] chars = strs[0].toCharArray();
        Arrays.sort(chars);
        mp.put(new String(chars), new ArrayList<>(List.of(strs[0])));
        for(int i=1;i<strs.length;i++){
            String s=strs[i];
            char[] schar = s.toCharArray();
            Arrays.sort(schar);
            if (mp.containsKey(new String(schar))){
                mp.get(new String(schar)).add(s);
            }
            else{
                char[] newchars = strs[i].toCharArray();
                Arrays.sort(newchars);
                mp.put(new String(newchars), new ArrayList<>(List.of(strs[i])));
            }
        }
        List<List<String>> ans =new ArrayList<>();
        for(ArrayList<String> values: mp.values()){
            ans.add(values);
        }
        return ans;
    }
}
