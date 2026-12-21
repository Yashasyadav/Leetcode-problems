class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int left=0;
        int c=0;
        int right=nums.size()-1;
        while(left<right){
            if((nums.get(left)+ nums.get(right))<target){
                c+=right-left;
                left++;
            }
            else{
                right--;
            }
        }
        return c;
    }
}