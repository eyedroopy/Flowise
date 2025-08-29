public class Main {
    
    public static void main(String[] args) {
        // Create a LabPrinter object
        LabPrinter printer = new LabPrinter();
        
        // Test the callMethodNamed method with different inputs
        callMethodNamed("print2Plus2", printer);
        callMethodNamed("printSecret", printer);
        callMethodNamed("unknownMethod", printer);
    }
    
    /**
     * Calls the appropriate method on the LabPrinter object based on methodName
     * @param methodName the name of the method to call
     * @param printer the LabPrinter object to call methods on
     */
    public static void callMethodNamed(String methodName, LabPrinter printer) {
        if (methodName.equals("print2Plus2")) {
            printer.print2Plus2();
        } else if (methodName.equals("printSecret")) {
            printer.printSecret();
        } else {
            System.out.println("Unknown method: " + methodName);
        }
    }
}