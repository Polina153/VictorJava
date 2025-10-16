public class Counter {
    //final Object MONITOR = new Object();

    private int value;

    void inc() {
        // synchronized (MONITOR) {
        value++;
        //}
    }

    void dec() {
        // synchronized (MONITOR) {
        value--;
        // }
    }

    public int getValue() {
        return value;
    }
}
