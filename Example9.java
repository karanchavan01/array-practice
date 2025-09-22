// Find minimum and maximum value of an array

import java.util.Arrays;
public class Example9 {
    static int max, min;
    public static void min_max(int[] numbers) {
        max = numbers[0];
        min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
    } 
    public static void main(String[] args) {
        int[] nums = {20, 30, 10, 40, 80, 50, 60, 70};
        min_max(nums);
        System.out.println("Original Array : " + Arrays.toString(nums));
        System.out.println("Minimum value : " + min);
        System.out.println("Maximum value : " + max);
    }
}