package exercise1;

public class Commission extends Hourly {
    private double totalSales;
    private double commissionRate;

    public Commission(String eName, String eAddress, String ePhone,
                      String socSecNumber, double rate, double commRate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        this.commissionRate = commRate;
        this.totalSales = 0;
    }

    public void addSales(double sales) {
        this.totalSales += sales;
    }

    @Override
    public double pay() {
        double hourlyPay = super.pay();
        double commissionPay = totalSales * commissionRate;
        double totalPay = hourlyPay + commissionPay;
        totalSales = 0;

        return totalPay;
    }

    @Override
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}