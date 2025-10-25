public class Main {
    public static void main(String[] args) {
        MobilListrik mbl1 = new MobilListrik("Tesla", 80, 20, 10);
        MotorListrik mtr1 = new MotorListrik("Polytron", 30, 10, 5);
        MobilListrik mbl2 = new MobilListrik("Chery J6", 60, 45, 12);
        MotorListrik mtr2 = new MotorListrik("Selis", 25, 20, 4);

        KendaraanListrik[] kendaraan = {mbl1, mtr1, mbl2, mtr2};
        double totalEnergiDibutuhkan = 0, totalWaktu = 0;
        System.out.println("========================================");
        System.out.println("       DAFTAR KENDARAAN LISTRIK");
        System.out.println("========================================");
        for (KendaraanListrik list : kendaraan){
            System.out.println("========================================");
            System.out.println("                " + list.getNama());
            System.out.println("========================================");
            System.out.println("Waktu: " + list.hitungWaktuPengisian() + 
                                " jam\nenergi: " + list.hitungEnergiDibutuhkan() + "kWh\n");
            totalEnergiDibutuhkan += list.hitungEnergiDibutuhkan();
            totalWaktu += list.hitungWaktuPengisian();
        }

        System.out.println("\nTotal waktu pengisian seluruh kendaraan: " + totalWaktu + " jam");
        System.out.println("Total energi dibutuhkan: " + totalEnergiDibutuhkan + " kWh");
    }
}
