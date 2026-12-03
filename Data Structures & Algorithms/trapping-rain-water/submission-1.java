class Solution {
    public int trap(int[] height) {
        int l=0;
        int r = height.length-1;
        int water =0 , lmax =height[l], rmax=height[r];
        while(l < r){
            if(lmax < rmax){
                l+=1;
                lmax = Math.max(lmax , height[l]);
                water +=lmax - height[l];
            }
            else{
                r -=1;
                rmax = Math.max(rmax , height[r]);
                water +=rmax - height[r];
            }
        }
        return water;
    }
}
