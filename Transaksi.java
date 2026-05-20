public class Transaksi {
    
    private String petugas;

    public Transaksi(String petugas) {
        this.petugas = petugas;
    }


    public void tampilIdentitas() {
        System.out.println("Nama petugas : " + petugas);
    }

    public void transaksiKendaraan(Kendaraan k, int hariSewa, double biaya) {

        double biayaAkhir =  k.hitungHarga(hariSewa) + k.hitungBiaya(biaya);
        
        if (k.getUnit() <= 0) {
            System.out.println("Status transaksi : Gagal");
            System.out.println("Alasan : Unit kendaraan tidak tersedia");
            return;
        } if (k.getKondisi() == "Rusak") {
            System.out.println("Status transaksi : Gagal");
            System.out.println("Alasan : kondisi kendaraan tidak bagus");
            return;
        } else {
            System.out.println("Status transaksi : Berhasil");
            System.out.println("Keterangan : " + k.getJenis() + " telah disewa");
            System.out.println("Total biaya : " + biayaAkhir);
            System.out.println("Sisa unit : " + (k.getUnit() - 1));
        }
    }
}
