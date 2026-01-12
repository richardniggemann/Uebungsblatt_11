package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
        int[] list = {2, 4, 2, 2, 3333, 4446, 6709, 2928201, 29292};
        System.out.println(Arrays.toString(mergeSort(list)));
    }

    public static int[] mergeSort(int[] list) {
        if (list.length <= 1) return list;
        int[] left = Arrays.copyOfRange(list, 0, list.length / 2);
        left = mergeSort(left);
        int[] right = Arrays.copyOfRange(list, list.length / 2, list.length);
        right = mergeSort(right);
        return merge(left, right);
    }

    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int leftIndex = 0;
        int rightIndex = 0;
        int i = 0;
        while (leftIndex < left.length || rightIndex < right.length) {
            if (leftIndex < left.length && (rightIndex >= right.length || left[leftIndex] <= right[rightIndex])) {
                result[rightIndex + leftIndex] = left[leftIndex];
                leftIndex++;
            } else {
                result[rightIndex + leftIndex] = right[rightIndex];
                rightIndex++;
            }
        }
        return result;
    }
}
