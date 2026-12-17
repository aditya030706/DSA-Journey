import java.util.Arrays;

public class leetcode1480 {
    public int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] + nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};

        leetcode1480 obj = new leetcode1480();
        int[] result = obj.runningSum(nums);

        System.out.println(Arrays.toString(result));
    }
}
