// Sum of all values in an array

public class Example2 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int sum = 0;

        /* simple for loop
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        System.out.println(sum);  */

        // enhanced for loop
        for(int number : nums) {
            sum += number;
        }
        System.out.println(sum);

        // alternate numbers sum of arrays
        int sum1 = 0, sum2 = 0;
        for(int i = 0; i < nums.length; i++) {
            if(i % 2 == 0) {
                sum1 += nums[i];
            } else {
                sum2 += nums[i];
            }
        }
        System.out.println(sum1);
        System.out.println(sum2);

        // sum of all even and odd numbers
        int[] numbers = {5, 10, 15, 20, 25, 30, 35, 40};
        int evenSum = 0, oddSum = 0;
        for(int number : numbers) {
            if(number % 2 == 0)
                evenSum += number;
            else
                oddSum += number;
        }

        System.out.println(evenSum);
        System.out.println(oddSum);
    }
}