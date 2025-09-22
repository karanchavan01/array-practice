// Remove specific element from an array

import java.util.Arrays;

public class Example6 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        System.out.println("Original Array : " + Arrays.toString(nums));
        int removeIndex = 1;
        int[] newArray = new int[nums.length - 1];
        /* 
        for(int i = removeIndex; i < nums.length - 1; i++) {
            nums[i] = nums[i + 1];
        } */
        for (int i = 0, j = 0; i < nums.length; i++) {
            if (i != removeIndex) {
                newArray[j++] = nums[i];
            }
        }
        System.out.println("New Array : " + Arrays.toString(newArray));
    }
}