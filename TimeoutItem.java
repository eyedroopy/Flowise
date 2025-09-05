/**
 * TimeoutItem represents a timeout item that stores a callback method and callback time.
 * It implements Comparable to allow TimeoutItems to be stored in a PriorityQueue
 * with higher priority given to items with lesser callbackTime values.
 */
public class TimeoutItem implements Comparable<TimeoutItem> {
    private final Runnable callbackMethod;
    private final long callbackTime;
    
    /**
     * Creates a new TimeoutItem.
     * @param callbackMethod The method to call when the timeout expires
     * @param callbackTime The time when this timeout should be executed (current time + delay)
     */
    public TimeoutItem(Runnable callbackMethod, long callbackTime) {
        this.callbackMethod = callbackMethod;
        this.callbackTime = callbackTime;
    }
    
    /**
     * Gets the callback method to execute when timeout expires.
     * @return The callback method
     */
    public Runnable getCallbackMethod() {
        return callbackMethod;
    }
    
    /**
     * Gets the time when this timeout should be executed.
     * @return The callback time in milliseconds
     */
    public long getCallbackTime() {
        return callbackTime;
    }
    
    /**
     * Compares this TimeoutItem with another based on callbackTime.
     * Items with earlier callback times have higher priority (lower values).
     * @param other The other TimeoutItem to compare to
     * @return negative if this item should execute before other, positive if after, 0 if same time
     */
    @Override
    public int compareTo(TimeoutItem other) {
        return Long.compare(this.callbackTime, other.callbackTime);
    }
    
    /**
     * Checks if this timeout item has expired (callback time <= current time).
     * @param currentTime The current time in milliseconds
     * @return true if the timeout has expired, false otherwise
     */
    public boolean isExpired(long currentTime) {
        return callbackTime <= currentTime;
    }
}