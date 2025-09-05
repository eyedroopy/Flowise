import java.util.PriorityQueue;

/**
 * TimeoutManager stores a priority queue of timeout items, each a (callback method, callback time) pair.
 * Each callback method is called approximately N milliseconds after the timeout is set, 
 * where N is the delay specified when adding the timeout item.
 * 
 * The timeout manager typically has an update method that is called by external code every so often,
 * ex: every 100 milliseconds. The manager's update method calls each expired timeout's callback method.
 */
public class TimeoutManager {
    private final PriorityQueue<TimeoutItem> timeoutQueue;
    private final MillisecondClock clock;
    
    /**
     * Creates a new TimeoutManager with the specified clock.
     * @param clock The clock to use for getting current time
     */
    public TimeoutManager(MillisecondClock clock) {
        this.clock = clock;
        this.timeoutQueue = new PriorityQueue<>();
    }
    
    /**
     * Adds a new timeout item to the priority queue that expires delayBeforeCallback milliseconds 
     * after the current time. The callbackMethod will be called when the timeout expires.
     * 
     * @param callbackMethod The method to call when the timeout expires
     * @param delayBeforeCallback The delay in milliseconds before calling the callback method
     */
    public void addTimeout(Runnable callbackMethod, long delayBeforeCallback) {
        long currentTime = clock.getTime();
        long callbackTime = currentTime + delayBeforeCallback;
        TimeoutItem timeoutItem = new TimeoutItem(callbackMethod, callbackTime);
        timeoutQueue.offer(timeoutItem);
    }
    
    /**
     * Dequeues and calls the callback method for each expired timeout item.
     * Uses TimeoutManager's clock field to get the current time.
     * A timeout item with a callback time ≤ the current time is said to be "expired".
     */
    public void update() {
        long currentTime = clock.getTime();
        
        // Process all expired timeout items
        while (!timeoutQueue.isEmpty() && timeoutQueue.peek().isExpired(currentTime)) {
            TimeoutItem expiredItem = timeoutQueue.poll();
            expiredItem.getCallbackMethod().run();
        }
    }
    
    /**
     * Gets the number of timeout items currently in the queue.
     * @return The number of pending timeout items
     */
    public int size() {
        return timeoutQueue.size();
    }
    
    /**
     * Checks if the timeout queue is empty.
     * @return true if there are no pending timeouts, false otherwise
     */
    public boolean isEmpty() {
        return timeoutQueue.isEmpty();
    }
    
    /**
     * Gets the next timeout item that will expire (without removing it from the queue).
     * @return The next TimeoutItem to expire, or null if the queue is empty
     */
    public TimeoutItem peek() {
        return timeoutQueue.peek();
    }
}