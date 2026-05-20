public class Main {
    public static void main(String[] args) {
        
        Kendaraan k1 = new Mobil("Aika", "Mobil", "Avanza", "Bagus", 1, 3, 100000, 5, "Manual");
        Kendaraan k2 = new Motor("Souka", "Motor", "Vario", "Bagus", 3, 1, 50000, "Matic");
        Transaksi p = new Transaksi("Ahzar");

        p.tampilIdentitas();
        k1.tampilInfo();
        p.transaksiKendaraan(k1, 3, 100000);
        System.out.println("================");
        System.out.println("\n");
        p.tampilIdentitas();
        k2.tampilInfo();
        p.transaksiKendaraan(k2, 1, 50000);
    }
}