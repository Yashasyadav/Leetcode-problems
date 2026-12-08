class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            boolean res= digits(nums[i]);
            if(res==true){
                count++;
            }
        }
        return count;
    }
        public boolean digits(int n){
            int c=0;
            while(n>0){
                n=n/10;
                c++;
            }
            if(c % 2==0){
                return true;
            }
            else{
                return false;
            }
        }
    
}