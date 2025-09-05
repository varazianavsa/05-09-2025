public class ObligasiTabungan {
    private double balance;
    private int monthsRemaining;
    private double rate;

    // Constructor
    public ObligasiTabungan(double balance, int months) {
        this.balance = balance;
        this.monthsRemaining = months;
        this.rate = tentukanRate(months);
    }

    // Tentukan suku bunga sesuai termin
    private double tentukanRate(int bulan) {
        if (bulan >= 0 && bulan <= 11)
            return 0.005 * 12;
        else if (bulan <= 23)
            return 0.01 * 12;
        else if (bulan <= 35)
            return 0.015 * 12;
        else if (bulan <= 47)
            return 0.02 * 12;
        else if (bulan <= 60)
            return 0.025 * 12;
        else
            return 0;
    }

    // Method earnInterest (dari slide)
    public void earnInterest() {
        if (monthsRemaining > 0) {
            balance += balance * rate / 12;
            monthsRemaining--;
            System.out.println("Balance: Rp" + balance);
            System.out.println("Rate: " + (rate * 100) + "% per tahun");
            System.out.println("Months Remaining: " + monthsRemaining);
        } else {
            System.out.println("Bond Matured");
        }
    }
}