class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int n=nums.length;
        int l=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        l=n*(n+1)/2-sum;
        return l;
    }
}