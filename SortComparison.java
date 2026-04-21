import java.util.Arrays;
import java.util.Random;

public class SortComparison {

    public static void main(String[] args) {
        for (int i = 0; i < 10000; i++) {
            int[] warmupArr = generateRandomArray(100);
            int[] warmupCopy = Arrays.copyOf(warmupArr, warmupArr.length);
            mergeSort(warmupArr, 0, warmupArr.length - 1);
            quickSort(warmupCopy, 0, warmupCopy.length - 1);
        }

        int[] sizes = {10, 50, 100, 1000, 10000, 100000, 500000};
        int numTrials = 20; 
        
        System.out.println(String.format("%-15s | %-25s | %-25s", "Array Size", "Merge Sort Time (ns)", "Quick Sort Time (ns)"));
        System.out.println("-----------------------------------------------------------------------");

        for (int size : sizes) {
            long totalMergeTime = 0;
            long totalQuickTime = 0;

            for (int t = 0; t < numTrials; t++) {
                int[] originalArray = generateRandomArray(size);
                
                int[] mergeArray = Arrays.copyOf(originalArray, originalArray.length);
                long startTime = System.nanoTime();
                mergeSort(mergeArray, 0, mergeArray.length - 1);
                long endTime = System.nanoTime();
                totalMergeTime += (endTime - startTime);
                
                int[] quickArray = Arrays.copyOf(originalArray, originalArray.length);
                startTime = System.nanoTime();
                quickSort(quickArray, 0, quickArray.length - 1);
                endTime = System.nanoTime();
                totalQuickTime += (endTime - startTime);
            }
            
            System.out.println(String.format("%-15d | %-25d | %-25d", size, totalMergeTime / numTrials, totalQuickTime / numTrials));
        }
    }

    public static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000000); 
        }
        return arr;
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; 
        int i = (low - 1); 

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
