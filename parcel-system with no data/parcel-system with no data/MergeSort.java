import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Stable Merge Sort: O(n log n) time and O(n) auxiliary space. */
public final class MergeSort {
    private MergeSort() { }

    public static <T> List<T> sort(List<T> input, Comparator<? super T> comparator) {
        List<T> result = new ArrayList<T>(input);
        if (result.size() < 2) return result;
        Object[] values = result.toArray();
        Object[] temp = new Object[values.length];
        mergeSort(values, temp, 0, values.length - 1, comparator);
        result.clear();
        for (Object value : values) {
            @SuppressWarnings("unchecked") T item = (T) value;
            result.add(item);
        }
        return result;
    }

    private static <T> void mergeSort(Object[] a, Object[] temp, int low, int high,
                                      Comparator<? super T> comparator) {
        if (low >= high) return;
        int mid = low + (high - low) / 2;
        mergeSort(a, temp, low, mid, comparator);
        mergeSort(a, temp, mid + 1, high, comparator);
        int i = low, j = mid + 1, k = low;
        while (i <= mid && j <= high) {
            @SuppressWarnings("unchecked") T left = (T) a[i];
            @SuppressWarnings("unchecked") T right = (T) a[j];
            if (comparator.compare(left, right) <= 0) temp[k++] = a[i++];
            else temp[k++] = a[j++];
        }
        while (i <= mid) temp[k++] = a[i++];
        while (j <= high) temp[k++] = a[j++];
        for (int x = low; x <= high; x++) a[x] = temp[x];
    }
}
