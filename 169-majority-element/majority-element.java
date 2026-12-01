class Solution {
    public int majorityElement(int[] nums) {
        int can = 0;
        int vot = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if(vot == 0){
                can = nums[i];
                vot = 1;
            }
            else if(can  == nums[i])vot++;
            else vot--;
        }
        return can;
    }
}