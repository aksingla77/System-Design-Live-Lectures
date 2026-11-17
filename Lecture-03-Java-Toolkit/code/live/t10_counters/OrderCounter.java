package t10_counters;

// Lecture 1's order counter, now shared by two waiters' tablets
class OrderCounter {
    private int count = 0;

    void next() {
        count++;
    }

    int get() {
        return count;
    }
}
