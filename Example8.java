// Insert an element into an array

import java.util.Arrays;

public class Example8 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int indexPos = 2;
        int newVal = 60;
        System.out.println("Original Array : " + Arrays.toString(nums));
        
        /* 
        for(int i = nums.length - 1; i > indexPos; i--) {
            nums[i] = nums[i - 1];
        }
        nums[indexPos] = newVal;
        System.out.println("New Array : " + Arrays.toString(nums));
        */

        int[] newArray = new int[nums.length + 1];
        for (int i = 0, j = 0; i < newArray.length; i++) {
            if (i == indexPos) {
                newArray[i] = newVal;   // insert new value
            } else {
                newArray[i] = nums[j++]; // copy old values
            }
        }
        System.out.println("New Array : " + Arrays.toString(newArray));
    }
}