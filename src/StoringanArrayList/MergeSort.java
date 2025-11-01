package StoringanArrayList;

import java.util.ArrayList;
import java.util.Comparator;

public class MergeSort {
    public static <T> void mergeSort(ArrayList<T> list, Comparator<T> comparator) {
        if (list.size() <= 1) {
            return;
        }
        mergeSortHelper(list, 0, list.size() - 1, comparator);
    }

    private static <T> void mergeSortHelper(ArrayList<T> list, int left, int right, Comparator<T> comparator) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortHelper(list, left, mid, comparator);
            mergeSortHelper(list, mid + 1, right, comparator);
            merge(list, left, mid, right, comparator);
        }
    }

    private static <T> void merge(ArrayList<T> list, int left, int mid, int right, Comparator<T> comparator) {
        // Create temporary arrays for the two halves
        ArrayList<T> leftHalf = new ArrayList<>();
        ArrayList<T> rightHalf = new ArrayList<>();

        // Copy data to temporary arrays
        for (int i = left; i <= mid; i++) {
            leftHalf.add(list.get(i));
        }
        for (int i = mid + 1; i <= right; i++) {
            rightHalf.add(list.get(i));
        }

        // Merge the temporary arrays back into list[left..right]
        int i = 0, j = 0, k = left;
        while (i < leftHalf.size() && j < rightHalf.size()) {
            if (comparator.compare(leftHalf.get(i), rightHalf.get(j)) <= 0) {
                list.set(k, leftHalf.get(i));
                i++;
            } else {
                list.set(k, rightHalf.get(j));
                j++;
            }
            k++;
        }

        // Copy remaining elements of leftHalf, if any
        while (i < leftHalf.size()) {
            list.set(k, leftHalf.get(i));
            i++;
            k++;
        }

        // Copy remaining elements of rightHalf, if any
        while (j < rightHalf.size()) {
            list.set(k, rightHalf.get(j));
            j++;
            k++;
        }
    }
}