// Sort numeric and string array

import java.util.Arrays;
import java.util.Collections;

public class Example1 {
    public static void main(String[] args) {
        int[] nums = {10, 30, 20, 50, 40};
        Integer[] numbers = {10, 30, 20, 50, 40};
        String[] names = {"Varad", "Ayush", "Karan", "Abhishek", "Ashitosh"};
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(names));

        // ascending order
        Arrays.sort(nums);
        Arrays.sort(names);
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(names));
        // descending order
        Arrays.sort(names, Collections.reverseOrder());
        Arrays.sort(numbers, Collections.reverseOrder());
        System.out.println(Arrays.toString(names));
        System.out.println(Arrays.toString(numbers));
    }
}