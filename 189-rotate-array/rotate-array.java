class Solution {
    public void rev(int left,int right,int []nums)
    {
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n=nums.length;
       int rot=k%n;
       rev(0,n-1,nums);
       rev(0,rot-1,nums);
       rev(rot,n-1,nums);
        
    }
}