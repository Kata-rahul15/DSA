class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum=0;
        int leftsum=0;
        for(int i=0;i<nums.length;i++){
            totalSum+= nums[i];
        }
        for(int j=0;j<nums.length;j++){
            int rightSum=totalSum - leftsum -nums[j];

            if(leftsum==rightSum){
                return j;
            }
            leftsum+=nums[j];
        }
        return -1;
    }
}