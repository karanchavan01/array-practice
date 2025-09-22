// Reverse an array of integer values

import java.util.Arrays;
public class Example10 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        System.out.println("Original Array : " + Arrays.toString(nums));
        for(int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - i - 1];
            nums[nums.length - i - 1] = temp;
        }
        System.out.println("Reversed Array : " + Arrays.toString(nums));
    }
}