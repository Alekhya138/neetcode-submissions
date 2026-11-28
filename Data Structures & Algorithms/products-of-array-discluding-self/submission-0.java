class Solution {
    public int[] productExceptSelf(int[] nums) {
        int res[] = new int[nums.length];
        int lt =1;
        for(int i=0;i<nums.length;i++){
            res[i] = lt;
            lt = lt * nums[i];
        }
        int rt = 1;
        for(int i=nums.length-1;i>=0;i--){
            res[i] = res[i] * rt;
            rt = rt * nums[i];
        }
        return res;
    }
}  
