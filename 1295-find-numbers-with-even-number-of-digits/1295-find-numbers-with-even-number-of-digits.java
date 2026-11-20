class Solution {
    public int findNumbers(int[] nums) {
        int evenCount=0;
        int[] digits=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            digits[i]=String.valueOf(nums[i]).length();
            if(digits[i]%2==0){
                evenCount++;
            }
        }
        return evenCount;
        
    }
}