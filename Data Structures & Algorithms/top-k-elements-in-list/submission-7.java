class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        List<Integer>[] ans=new List[n+1];

        for(int i=0;i<=n;i++){
            ans[i]=new ArrayList<>();
        }
        
        Map<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            mp.merge(nums[i],1,Integer::sum);
        }
        
        for(Map.Entry<Integer,Integer> entry: mp.entrySet()){
            ans[entry.getValue()].add(entry.getKey());
        }

        int res[]=new int[k];
        int q=0;
        for(int i=n;i>0 && q<k;i--){
            for (int j : ans[i]){
                res[q]=j;
                q++;
                if(q==k){
                    return res;
                }
            }
        }
        return res;
    }
}
