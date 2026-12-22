import java.util.Arrays;

public class Sorter {
    public static long comparisonCount = 0;

    private static boolean isGreater(Runner left, Runner right) {
        comparisonCount++;
        return left.compareTo(right) > 0;
    }

    public static void selectionSort(Runner[] runners) {
        for (int i = 0; i < runners.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < runners.length; j++) {
                if (isGreater(runners[minIndex], runners[j])) {
                    minIndex = j;
                }
            }
            Runner temp = runners[i];
            runners[i] = runners[minIndex];
            runners[minIndex] = temp;
        }
    }

    public static void insertionSort(Runner[] runners) {
        for (int i = 1; i < runners.length; i++) {
            Runner current = runners[i];
            int j = i - 1;
            while (j >= 0 && isGreater(runners[j], current)) {
                runners[j + 1] = runners[j];
                j--;
            }
            runners[j + 1] = current;
        }
    }

    public static Runner[] mergeSort(Runner[] runners) {
        if (runners.length <= 1) {
            return runners;
        }
        int mid = runners.length / 2;
        Runner[] leftHalf = Arrays.copyOfRange(runners, 0, mid);
        Runner[] rightHalf = Arrays.copyOfRange(runners, mid, runners.length);

        Runner[] sortedLeft = mergeSort(leftHalf);
        Runner[] sortedRight = mergeSort(rightHalf);
        return merge(sortedLeft, sortedRight);
    }

    private static Runner[] merge(Runner[] left, Runner[] right) {
        Runner[] merged = new Runner[left.length + right.length];
        int leftIndex = 0, rightIndex = 0, mergedIndex = 0;

        while (leftIndex < left.length && rightIndex < right.length) {
            if (!isGreater(left[leftIndex], right[rightIndex])) {
                merged[mergedIndex++] = left[leftIndex++];
            } else {
                merged[mergedIndex++] = right[rightIndex++];
            }
        }
        while (leftIndex < left.length) {
            merged[mergedIndex++] = left[leftIndex++];
        }
        while (rightIndex < right.length) {
            merged[mergedIndex++] = right[rightIndex++];
        }

        return merged;
    }
}
