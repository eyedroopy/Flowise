/**
 * MillisecondClock is an abstract base class for a clock.
 * The getTime() method returns an integer indicating the clock's current time, in milliseconds.
 */
public abstract class MillisecondClock {
    
    /**
     * Gets the current time in milliseconds.
     * @return The current time as a long value in milliseconds
     */
    public abstract long getTime();
}