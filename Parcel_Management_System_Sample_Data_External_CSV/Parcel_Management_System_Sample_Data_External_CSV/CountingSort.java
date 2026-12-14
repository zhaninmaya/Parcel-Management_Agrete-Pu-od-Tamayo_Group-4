import java.util.ArrayList;
import java.util.List;

/** Stable O(n + k) counting sort for the four fixed priority levels. */
public final class CountingSort {
    private CountingSort() { }

    public static List<Parcel> byPriority(List<Parcel> parcels) {
        int k = Priority.values().length;
        int[] count = new int[k];
        for (Parcel p : parcels) count[p.getPriority().rank()]++;

        int[] next = new int[k];
        for (int i = 1; i < k; i++) next[i] = next[i - 1] + count[i - 1];

        Parcel[] output = new Parcel[parcels.size()];
        for (Parcel p : parcels) output[next[p.getPriority().rank()]++] = p;
        List<Parcel> result = new ArrayList<Parcel>(output.length);
        for (Parcel p : output) result.add(p);
        return result;
    }
}
