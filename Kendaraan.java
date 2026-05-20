public abstract class Kendaraan {
    
    private String pelanggan;
    private String jenis;
    private String nama;
    private String kondisi;
    private int unit;
    private int hariSewa;
    private double biaya;

    public Kendaraan(String pelanggan, String jenis, String nama, String kondisi, int unit, int hariSewa, double biaya) {
        this.pelanggan = pelanggan;
        this.jenis = jenis;
        this.nama = nama;
        this.kondisi = kondisi;
        this.unit = unit;
        this.hariSewa = hariSewa;
        this.biaya = biaya;
    }
    public String getJenis() {
        return jenis;
    }

    public int getUnit() {
        return unit;
    }

    public void setUnit(int unit) {
        unit = unit - 1;
    }

    public String getKondisi() {
        return kondisi;
    }

    public void tampilInfo() {
        System.out.println("Pelanggan : " + pelanggan);
        System.out.println("Jenis kendaraan : " + jenis);
        System.out.println("Nama kendaraan " + nama);
        System.out.println("Kondisi : " + kondisi);
        System.out.println("Unit : " + unit);
        System.out.println("Hari Sewa : " + hariSewa);
    }

    public double hitungHarga(int hariSewa) {
        return hariSewa * biaya;
    }

    public abstract double hitungBiaya(double biaya);

}
