import java.util.ArrayList;
import java.util.List;

/**
 * Main class contains automated tests for the TimeoutManager implementation.
 * Each test adds timeouts and invokes updates at various times, then verifies 
 * that the proper callback methods are called during each update.
 */
public class Main {
    private static int testsPassed = 0;
    private static int testsTotal = 0;
    
    public static void main(String[] args) {
        System.out.println("Running TimeoutManager Tests...\n");
        
        test1_BasicTimeoutFunctionality();
        test2_MultipleTimeoutsWithDifferentDelays();
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Tests passed: " + testsPassed + "/" + testsTotal);
        
        if (testsPassed == testsTotal) {
            System.out.println("All tests passed! ✓");
        } else {
            System.out.println("Some tests failed! ✗");
        }
    }
    
    /**
     * Test 1: Basic timeout functionality
     * Tests the example from the requirements:
     * - At time t = 0, a 500 millisecond timeout is set for method A
     * - At time t = 100, a 3000 millisecond timeout is set for method B  
     * - At time t = 2000, a 1000 millisecond timeout is set for method C
     * 
     * Expected callback order:
     * - Call method A at time t = 0 + 500 = 500
     * - Call method C at time t = 2000 + 1000 = 3000
     * - Call method B at time t = 100 + 3000 = 3100
     */
    private static void test1_BasicTimeoutFunctionality() {
        testsTotal++;
        System.out.println("Test 1: Basic timeout functionality");
        
        TestClock clock = new TestClock(0);
        TimeoutManager manager = new TimeoutManager(clock);
        List<String> callOrder = new ArrayList<>();
        
        // At time t = 0, set 500ms timeout for method A
        clock.setTime(0);
        manager.addTimeout(() -> callOrder.add("A"), 500);
        
        // At time t = 100, set 3000ms timeout for method B
        clock.setTime(100);
        manager.addTimeout(() -> callOrder.add("B"), 3000);
        
        // At time t = 2000, set 1000ms timeout for method C
        clock.setTime(2000);
        manager.addTimeout(() -> callOrder.add("C"), 1000);
        
        // Update at time t = 500 - should call method A
        clock.setTime(500);
        manager.update();
        
        // Update at time t = 3000 - should call method C
        clock.setTime(3000);
        manager.update();
        
        // Update at time t = 3100 - should call method B
        clock.setTime(3100);
        manager.update();
        
        // Verify the callback order
        List<String> expected = List.of("A", "C", "B");
        if (callOrder.equals(expected)) {
            System.out.println("✓ PASSED: Callbacks executed in correct order: " + callOrder);
            testsPassed++;
        } else {
            System.out.println("✗ FAILED: Expected " + expected + " but got " + callOrder);
        }
    }
    
    /**
     * Test 2: Multiple timeouts with different delays and batch updates
     * Tests more complex scenarios with multiple timeouts expiring at the same time
     */
    private static void test2_MultipleTimeoutsWithDifferentDelays() {
        testsTotal++;
        System.out.println("\nTest 2: Multiple timeouts with different delays");
        
        TestClock clock = new TestClock(0);
        TimeoutManager manager = new TimeoutManager(clock);
        List<String> callOrder = new ArrayList<>();
        
        // Add multiple timeouts at time 0
        manager.addTimeout(() -> callOrder.add("Fast1"), 100);   // expires at 100
        manager.addTimeout(() -> callOrder.add("Fast2"), 100);   // expires at 100
        manager.addTimeout(() -> callOrder.add("Medium"), 200);  // expires at 200
        manager.addTimeout(() -> callOrder.add("Slow"), 500);    // expires at 500
        
        // Update at time 50 - nothing should expire
        clock.setTime(50);
        manager.update();
        
        // Update at time 100 - Fast1 and Fast2 should expire
        clock.setTime(100);
        manager.update();
        
        // Update at time 200 - Medium should expire
        clock.setTime(200);
        manager.update();
        
        // Update at time 500 - Slow should expire
        clock.setTime(500);
        manager.update();
        
        // Verify we got all callbacks
        boolean hasAllCallbacks = callOrder.contains("Fast1") && 
                                callOrder.contains("Fast2") && 
                                callOrder.contains("Medium") && 
                                callOrder.contains("Slow");
        
        // Verify Fast1 and Fast2 came before Medium, and Medium came before Slow
        int fast1Pos = callOrder.indexOf("Fast1");
        int fast2Pos = callOrder.indexOf("Fast2");
        int mediumPos = callOrder.indexOf("Medium");
        int slowPos = callOrder.indexOf("Slow");
        
        boolean correctOrder = fast1Pos < mediumPos && fast2Pos < mediumPos && 
                              mediumPos < slowPos && fast1Pos >= 0 && fast2Pos >= 0;
        
        if (hasAllCallbacks && correctOrder) {
            System.out.println("✓ PASSED: All callbacks executed in correct time order: " + callOrder);
            testsPassed++;
        } else {
            System.out.println("✗ FAILED: Incorrect callback execution");
            System.out.println("  Call order: " + callOrder);
            System.out.println("  Has all callbacks: " + hasAllCallbacks);
            System.out.println("  Correct order: " + correctOrder);
        }
    }
}