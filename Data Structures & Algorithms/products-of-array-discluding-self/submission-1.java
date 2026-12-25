class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] prefix=new int[n];
        int[] suffix=new int[n];
        int[] ans=new int[n];
        prefix[0]=nums[0]*1;
        suffix[n-1]=nums[n-1];
        //nums=[4,3,2,1,2]
        // prefix=[4,12,24,24,48]
        for(int i=1;i<n;i++){
            prefix[i]=nums[i]*prefix[i-1];
            //suffix=[48,12,4,2,2]
            suffix[n-i-1]=nums[n-i-1]*suffix[n-i];
        }
        ans[0]=1*suffix[1];
        ans[n-1]=prefix[n-2]*1;
        for(int i=1;i<n-1;i++){
            ans[i]=prefix[i-1]*suffix[i+1];
        }
        return ans;
    }
}  


