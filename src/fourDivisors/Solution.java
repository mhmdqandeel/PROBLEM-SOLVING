package fourDivisors;

class Solution {
    public int sumFourDivisors(int[] nums) {
        int totalSum = 0;

        for (int num : nums) {
            int sum = 0;
            int count = 0;

            for (int i = 1; i * i <= num; i++) {
                if (num % i == 0) {
                    int otherDivisor = num / i;

                    count++;
                    sum += i;

                    if (otherDivisor != i) {
                        count++;
                        sum += otherDivisor;
                    }

                    if (count > 4) break;
                }
            }

            if (count == 4) totalSum += sum;
        }

        return totalSum;
    }
}
