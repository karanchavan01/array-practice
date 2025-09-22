// Copy an array by iterating the array

import java.util.Arrays;

public class Example7 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int[] newNums = new int[nums.length];
        System.out.println("Original Array : " + Arrays.toString(nums));
        for(int i = 0; i < nums.length; i++) {
            newNums[i] = nums[i];
        }
        System.out.println("New Array : " + Arrays.toString(newNums));
    }
}