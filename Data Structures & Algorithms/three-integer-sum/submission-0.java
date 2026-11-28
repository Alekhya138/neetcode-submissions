class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> al1 = new ArrayList<>();
       
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){ 
            if( i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            int j=i+1;
            int k = nums.length-1;
            while(j < k){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum < 0){
                    j+=1;
                }
                else if(sum > 0){
                    k -=1;
                }
                else{
                     List<Integer> al2 = new ArrayList<>();
                    al2.add(nums[i]);
                    al2.add(nums[j]);
                    al2.add(nums[k]);
                    al1.add(al2);

                    j+=1;
                    k-=1;

                    while( j < k && nums[j]==nums[j-1]){
                       j+=1;
                    }
                    while( j < k && nums[k]==nums[k-1]){
                       k-=1;
                    }
                }
            }
        }
        return al1;
    }
}
