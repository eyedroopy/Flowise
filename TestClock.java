/**
 * TestClock extends MillisecondClock and allows the clock's time to be set via the setTime() method.
 * This is used for testing purposes to simulate different times during grading.
 */
public class TestClock extends MillisecondClock {
    private long currentTime;
    
    /**
     * Creates a new TestClock with initial time of 0.
     */
    public TestClock() {
        this.currentTime = 0;
    }
    
    /**
     * Creates a new TestClock with the specified initial time.
     * @param initialTime The initial time in milliseconds
     */
    public TestClock(long initialTime) {
        this.currentTime = initialTime;
    }
    
    /**
     * Gets the current time in milliseconds.
     * @return The current time as set by setTime()
     */
    @Override
    public long getTime() {
        return currentTime;
    }
    
    /**
     * Sets the current time of the clock.
     * @param time The new time in milliseconds
     */
    public void setTime(long time) {
        this.currentTime = time;
    }
    
    /**
     * Advances the clock by the specified amount of milliseconds.
     * @param milliseconds The number of milliseconds to advance
     */
    public void advance(long milliseconds) {
        this.currentTime += milliseconds;
    }
}