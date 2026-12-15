class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i;
        List<List<Integer>>temp=new ArrayList<>();
        Arrays.sort(nums);
        for(i=0;i<nums.length-2;i++){
            int j=i+1;
            int k=nums.length-1;
            if( i!=0 && nums[i]==nums[i-1]){
                continue;
            }
            while(j<k){
            if(nums[j]+nums[k]==-nums[i]){
                temp.add(Arrays.asList(nums[i], nums[j], nums[k]));
                j++;
                k--;
              while(j < k && nums[j] == nums[j-1]){
    j++;
}

while(j < k && nums[k] == nums[k+1]){
    k--;
}
            }
            else if(nums[j]+nums[k]<-nums[i]){
                 j++;
                 while( j<k && nums[j]==nums[j-1]){
                    j++;
                 }
            }
            else{
                k--;
                while(j<k && nums[k]==nums[k+1]){
                    k--;
                }
            }
            }

        }
        return temp;
    }
}