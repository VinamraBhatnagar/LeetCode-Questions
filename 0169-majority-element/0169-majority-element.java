class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int hold=0;
        for(int i=0;i<n;i++){
            int count=1;
            hold=nums[i];
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>n/2){
                return hold;
            }
            
        }
        return 0;
    }
}