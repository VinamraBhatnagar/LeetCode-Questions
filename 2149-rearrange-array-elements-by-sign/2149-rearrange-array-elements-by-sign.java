class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[]arr=new int[n];
        int l=0;
        int r=1;
        int j=0;
        while(l<n){
            if(nums[l]>0){
                arr[j]=nums[l];
                j+=2;
                l++;
            }
            else{
                arr[r]=nums[l];
                r+=2;
                l++;
            }
        }
        return arr;
    }
}