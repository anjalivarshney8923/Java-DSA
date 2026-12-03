class Solution {
    public int firstMissingPositive(int[] nums) {

        int i = 0;

        while(i < nums.length)
        {
            if(nums[i] >= 1 && nums[i] <= nums.length && nums[nums[i] - 1] != nums[i])
            {
                int correctIndex = nums[i] - 1;

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }

            else
            {
                i++;
            }
        }

        int ans = nums.length + 1;
        for(int j = 0; j < nums.length; j++)
        {
            if(nums[j] != j + 1)
            {
                ans = j + 1;
                break;
            }
        }
        return ans;
    }
}