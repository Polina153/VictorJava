public final class Month {

    private static final Month[] VALUES;

    private final int order;

    static {
        VALUES = new Month[] {
                new Month(0), // JANUARY
                new Month(1), // FEBRUARY
                new Month(2), // MARCH
                new Month(3), // APRIL
                new Month(4), // MAY
                new Month(5), // JUNE
                new Month(6), // JULY
                new Month(7), // AUGUST
                new Month(8), // SEPTEMBER
                new Month(9), // OCTOBER
                new Month(10), // NOVEMBER
                new Month(11)  // DECEMBER
        };
    }

    public static final Month JANUARY = VALUES[0];
    public static final Month FEBRUARY = VALUES[1];
    public static final Month MARCH = VALUES[2];
    public static final Month APRIL = VALUES[3];
    public static final Month MAY = VALUES[4];
    public static final Month JUNE = VALUES[5];
    public static final Month JULY = VALUES[6];
    public static final Month AUGUST = VALUES[7];
    public static final Month SEPTEMBER = VALUES[8];
    public static final Month OCTOBER = VALUES[9];
    public static final Month NOVEMBER = VALUES[10];
    public static final Month DECEMBER = VALUES[11];

    private Month(int order) {
        this.order = order;
    }

    public int ordinal() {
        return order;
    }

    public static Month[] values() {
        return VALUES.clone();
    }
}