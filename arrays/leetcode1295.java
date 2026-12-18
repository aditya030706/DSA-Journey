public class leetcode1295 {
    public int findNumbers(int[] nums) {
        int count = 0;

        for (int num : nums) {
            if (hasEvenNumberOfDigits(num)) {
                count++;
            }
        }

        return count;
    }

    private boolean hasEvenNumberOfDigits(int num) {
        int digitCount = 0;

        while (num != 0) {
            num /= 10;
            digitCount++;
        }

        return digitCount % 2 == 0;
    }

    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 6, 7896};

        leetcode1295 obj = new leetcode1295();
        int result = obj.findNumbers(nums);

        System.out.println(result);
    }
}
