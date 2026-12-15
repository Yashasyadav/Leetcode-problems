class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=firstt(nums,target);
        int last=lastt(nums,target);
        int[] res=new int[2];
        res[0]=first;
        res[1]=last;
        return res;
    }
        int firstt(int[] nums, int target){
            int left=0;
            int right=nums.length-1;
            int ans=-1;
            while(left<=right){
                int mid=left+(right-left)/2;
                if(nums[mid]==target){
                    ans=mid;
                    right=mid-1;
                }
                else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            }
            return ans;
        }

        int lastt(int[] nums, int target){
            int left=0;
            int right=nums.length-1;
            int ans=-1;
            while(left<=right){
                int mid=left+(right-left)/2;
                if(nums[mid]==target){
                    ans=mid;
                    left=mid+1;
                }
                else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            }
            return ans;
        }
    
}