/** Delivery priority levels. Lower rank means more urgent. */
public enum Priority {
    EXPRESS(0), HIGH(1), STANDARD(2), ECONOMY(3);

    private final int rank;
    Priority(int rank) { this.rank = rank; }
    public int rank() { return rank; }

    public static Priority fromNumber(int number) {
        Priority[] values = values();
        if (number < 1 || number > values.length) throw new IllegalArgumentException("Priority must be from 1 to " + values.length);
        return values[number - 1];
    }
}
