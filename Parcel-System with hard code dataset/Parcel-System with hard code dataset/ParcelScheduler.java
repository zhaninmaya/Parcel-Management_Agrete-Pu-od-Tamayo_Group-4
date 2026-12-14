import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Parcel CRUD operations and delivery scheduling using sorting algorithms. */
public class ParcelScheduler {
    private final List<Parcel> parcels = new ArrayList<Parcel>();

    public boolean add(Parcel parcel) {
        if (findById(parcel.getId()) != null) return false;
        parcels.add(parcel);
        return true;
    }

    public void addAll(Collection<Parcel> items) {
        for (Parcel p : items) add(p);
    }

    public int size() { return parcels.size(); }
    public List<Parcel> allParcels() { return new ArrayList<Parcel>(parcels); }

    public Parcel findById(String id) {
        if (id == null) return null;
        for (Parcel p : parcels) if (p.getId().equalsIgnoreCase(id.trim())) return p;
        return null;
    }

    public boolean update(String id, String recipient, String area, LocalDateTime deadline,
                          Priority priority, DeliveryStatus status) {
        for (int i = 0; i < parcels.size(); i++) {
            if (parcels.get(i).getId().equalsIgnoreCase(id.trim())) {
                parcels.set(i, parcels.get(i).updated(recipient, area, deadline, priority, status));
                return true;
            }
        }
        return false;
    }

    public boolean remove(String id) {
        Parcel parcel = findById(id);
        return parcel != null && parcels.remove(parcel);
    }

    public List<Parcel> sortedByDeadline() {
        return MergeSort.sort(parcels, Comparator.comparing(Parcel::getDeadline)
                .thenComparing(Parcel::getId));
    }

    public List<Parcel> sortedByPriorityThenDeadline() {
        return CountingSort.byPriority(sortedByDeadline());
    }

    /** Areas are ordered by best priority present, then earliest deadline, then area name. */
    public LinkedHashMap<String, List<Parcel>> deliveryPlanByArea() {
        Map<String, List<Parcel>> buckets = new HashMap<String, List<Parcel>>();
        for (Parcel p : parcels) {
            if (p.getStatus() == DeliveryStatus.DELIVERED) continue;
            if (!buckets.containsKey(p.getArea())) buckets.put(p.getArea(), new ArrayList<Parcel>());
            buckets.get(p.getArea()).add(p);
        }
        final Map<String, List<Parcel>> sortedBuckets = new HashMap<String, List<Parcel>>();
        for (Map.Entry<String, List<Parcel>> entry : buckets.entrySet()) {
            List<Parcel> byDeadline = MergeSort.sort(entry.getValue(), Comparator
                    .comparing(Parcel::getDeadline).thenComparing(Parcel::getId));
            sortedBuckets.put(entry.getKey(), CountingSort.byPriority(byDeadline));
        }
        List<String> areas = new ArrayList<String>(sortedBuckets.keySet());
        areas = MergeSort.sort(areas, (a, b) -> {
            Parcel pa = sortedBuckets.get(a).get(0), pb = sortedBuckets.get(b).get(0);
            int priorityCompare = Integer.compare(pa.getPriority().rank(), pb.getPriority().rank());
            if (priorityCompare != 0) return priorityCompare;
            int deadlineCompare = pa.getDeadline().compareTo(pb.getDeadline());
            return deadlineCompare != 0 ? deadlineCompare : a.compareToIgnoreCase(b);
        });
        LinkedHashMap<String, List<Parcel>> plan = new LinkedHashMap<String, List<Parcel>>();
        for (String area : areas) plan.put(area, sortedBuckets.get(area));
        return plan;
    }

    public List<Parcel> overdue(LocalDateTime now) {
        List<Parcel> late = new ArrayList<Parcel>();
        for (Parcel p : parcels) {
            if (p.getStatus() != DeliveryStatus.DELIVERED && p.getDeadline().isBefore(now)) late.add(p);
        }
        return MergeSort.sort(late, Comparator.comparing(Parcel::getDeadline));
    }
}
