import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Immutable parcel record. Updates create a replacement Parcel object. */
public final class Parcel {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final String id;
    private final String recipient;
    private final String area;
    private final LocalDateTime deadline;
    private final Priority priority;
    private final DeliveryStatus status;

    public Parcel(String id, String recipient, String area, LocalDateTime deadline, Priority priority) {
        this(id, recipient, area, deadline, priority, DeliveryStatus.PENDING);
    }

    public Parcel(String id, String recipient, String area, LocalDateTime deadline,
                  Priority priority, DeliveryStatus status) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Parcel ID cannot be empty.");
        if (recipient == null || recipient.trim().isEmpty()) throw new IllegalArgumentException("Recipient cannot be empty.");
        if (area == null || area.trim().isEmpty()) throw new IllegalArgumentException("Destination area cannot be empty.");
        if (deadline == null || priority == null || status == null) throw new IllegalArgumentException("Deadline, priority, and status are required.");
        this.id = id.trim().toUpperCase();
        this.recipient = recipient.trim();
        this.area = area.trim();
        this.deadline = deadline;
        this.priority = priority;
        this.status = status;
    }

    public String getId() { return id; }
    public String getRecipient() { return recipient; }
    public String getArea() { return area; }
    public LocalDateTime getDeadline() { return deadline; }
    public Priority getPriority() { return priority; }
    public DeliveryStatus getStatus() { return status; }

    public Parcel updated(String recipient, String area, LocalDateTime deadline,
                          Priority priority, DeliveryStatus status) {
        return new Parcel(id, recipient, area, deadline, priority, status);
    }

    @Override public String toString() {
        return String.format("%-9s | %-18s | %-15s | %-8s | %-10s | %s",
                id, recipient, area, priority, status, deadline.format(FMT));
    }
}
