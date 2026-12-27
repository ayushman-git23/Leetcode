class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] res={-1,-1};
        res[0]=findLeftBound(nums,target);
        if(res[0]==-1){
            return res;
        }
        res[1]=findRightBound(nums,target);
        return res;
    }

        private int findLeftBound(int[] nums,int target){
            int low=0;
            int high=nums.length-1;
            int index=-1;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(nums[mid]==target){
                    index=mid;
                    high=mid-1;
                }
                else if(nums[mid]<target){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
                
            }
            return index;
        }
        private int findRightBound(int[] nums,int target){
            int low=0;
            int high=nums.length-1;
            int index=-1;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(nums[mid]==target){
                    index=mid;
                    low=mid+1;
                }
                else if(nums[mid]<target){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
                return index;
        }
}
            
        
