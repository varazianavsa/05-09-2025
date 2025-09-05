public class SavingsAccount3 {
    public static void main(String[] args) {
        // contoh: investasi Rp1.000.000 dengan termin 12 bulan
        ObligasiTabungan obligasi = new ObligasiTabungan(1000000, 12);

        // simulasi bulan demi bulan
        for (int i = 0; i < 13; i++) {
            obligasi.earnInterest();
            System.out.println("-----------");
        }
    }
}
