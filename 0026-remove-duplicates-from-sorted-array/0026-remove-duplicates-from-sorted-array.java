class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int l=0;
        int r=1;
        while(r<n){
            if(nums[r]==nums[l]){
                r++;
            }
            else{
                l++;
                int temp=nums[l];
                nums[l]=nums[r];
                nums[r]=temp;
                r++;
            }
        }
        return l+1;
    }
}