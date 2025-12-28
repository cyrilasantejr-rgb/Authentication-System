package Project2;

public class PayrollSystem {
    public static void main(String[] args) {
        //this is a declaration for our salaried worker
        SalariedWorker sw = new SalariedWorker("Shashank", "Arora", 60000);
        System.out.println(sw); // Print worker details
        System.out.println("Paycheck: " + sw.GetPaycheck()); // Print paycheck

        // declaration 2
        HourlyWorker hw = new HourlyWorker("John", "Doe", 20, 160);
        System.out.println(hw); // Print worker details
        System.out.println("Paycheck: " + hw.GetPaycheck()); // Print paycheck
    }
}