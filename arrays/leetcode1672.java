public class leetcode1672 {
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;

        for (int[] account : accounts) {
            int currentWealth = 0;
            for (int money : account) {
                currentWealth += money;
            }
            maxWealth = Math.max(maxWealth, currentWealth);
        }

        return maxWealth;
    }

    public static void main(String[] args) {
        int[][] accounts = {{1, 2, 3}, {3, 2, 1}};

        leetcode1672 obj = new leetcode1672();
        int result = obj.maximumWealth(accounts);

        System.out.println(result);
    }
}
