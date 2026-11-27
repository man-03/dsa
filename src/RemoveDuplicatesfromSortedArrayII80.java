class Solution {
    public int removeDuplicates(int[] nums) {
        int z = nums.length;
        for (int i = 0; i < z; i++) {
            int j = i + 1, count = 1;
            while (j < z && nums[j] == nums[j - 1]) {
                count++;
                j++;
            }
            while (count > 2) {
                for (int k = i; k < z - 1; k++) {
                    nums[k] = nums[k + 1];
                }
                z--;
                count--;
            }
        }
        return z;
    }
}