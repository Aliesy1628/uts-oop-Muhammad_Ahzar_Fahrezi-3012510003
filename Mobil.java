public class Mobil extends Kendaraan {

    private int jumlahKursi;
    private String transmisi;
    
    public Mobil(String pelanggan, String jenis, String nama, String kondisi, int unit, int hariSewa, double biaya, int jumlahKursi, String transmisi) {
        super(pelanggan, jenis, nama, kondisi, unit, hariSewa, biaya);
        this.jumlahKursi = jumlahKursi;
        this.transmisi = transmisi;
    }
    
    @Override
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("==== Informasi tambahan ====");
        System.out.println("Jumlah Kursi : " + jumlahKursi);
        System.out.println("Transmisi : " + transmisi);
    }

    @Override
    public double hitungBiaya(double biaya) {
        if (jumlahKursi > 4) {
            return biaya * 0.20;
        } else {
            return 0;
        }
    }

    public double hitungBiayaAkhir(int hariSewa, double biaya) {
        return hitungHarga(hariSewa) + hitungBiaya(biaya);
    }
}
