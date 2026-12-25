class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> st=new HashSet<>();
        for(int n:nums){
            st.add(n);
        }

        int max=0;
        for (int n:st){
            if(!(st.contains(n-1))){
                int curr=n;
                int len=1;
                while(st.contains(curr+1)){
                    curr++;
                    len++;
                }
                max=Math.max(max,len);
            }
        }
        return max;
    }
}
