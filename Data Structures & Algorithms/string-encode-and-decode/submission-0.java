class Solution {

    public String encode(List<String> strs) {
        int n=strs.size();
        String sm="";
        for(String s: strs){
            int m=s.length();
            sm=sm+String.valueOf(m);
            sm=sm+"#"+s;
        }
        System.out.println(sm);
        decode(sm);
        return sm;
    }

    public List<String> decode(String str) {
        List<String> sm=new ArrayList<>();
        List<Character> strList = new ArrayList<>();
        for (char c : str.toCharArray()) {
            strList.add(c);
        }
        int i=0;
        while(i<strList.size()){
            String num="";
            String word="";
            while(strList.get(i)!='#'){
                num=num+strList.get(i);
                i++;
            }
            int dig= Integer.parseInt(num);    
            if(strList.get(i)=='#'){
                for(int j=i+1;j<i+1+dig && j<strList.size();j++){
                    word=word+strList.get(j);
                }
                i=i+dig+1;
                sm.add(word);
            }
            
        }

        return sm;
    }
}
