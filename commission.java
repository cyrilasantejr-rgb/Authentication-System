package Project2;

public class commission extends Employee {
    private float yearlyBasePay; // Base salary for commissioned workers
    private float commissionRate; // Commission rate (percentage of sales)
    private float totalSales; // Total sales made by the worker

    // Constructor for commissioned employees
    public commission(String firstName, String lastName, float yearlyBasePay, float commissionRate) {
        super(firstName, lastName);
        this.yearlyBasePay = yearlyBasePay;
        this.commissionRate = commissionRate;
        this.totalSales = 0; // Initialize total sales to 0
    }

    // Getter and setter for yearly base pay
    public float getYearlyBasePay() {
        return yearlyBasePay;
    }

    public void setYearlyBasePay(float yearlyBasePay) {
        this.yearlyBasePay = yearlyBasePay;
    }

    // Getter and setter for commission rate
    public float getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(float commissionRate) {
        this.commissionRate = commissionRate;
    }

    // Getter and setter for total sales
    public float getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(float totalSales) {
        this.totalSales = totalSales;
    }

    // Calculate paycheck as base pay + commission from sales
    @Override
    public float GetPaycheck() {
        return (yearlyBasePay / 12) + (totalSales * commissionRate);
    }

    @Override
    public String toString() {
        return super.toString() + ", Base Pay: " + yearlyBasePay + ", Commission Rate: " + commissionRate;
    }
}