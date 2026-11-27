class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for (int i=0; i<nums.length; i++) {
            int a = nums[i];
            int digits = 0;
            do {
                a/=10;
                digits++;
            } while(a != 0);
            if(digits%2==0) {
                count++;
            }
        }
        return count;
    }
}