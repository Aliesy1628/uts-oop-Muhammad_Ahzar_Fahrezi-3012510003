public class Motor extends Kendaraan {
    private String jenisMotor;

    public Motor(String pelanggan, String jenis, String nama, String kondisi, int unit, int hariSewa, double biaya, String jenisMotor) {
        super(pelanggan, jenis, nama, kondisi, unit, hariSewa, biaya);
        this.jenisMotor = jenisMotor;
    }

    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("==== Informasi tambahan ====");
        System.out.println("Jenis motor : " + jenisMotor);
    }

    @Override
    public double hitungBiaya(double biaya) {
        if (jenisMotor == "Sport") {
            return biaya * 0.15;
        } else {
            return 0;
        }
    }

    public double hitungBiayaAkhir(int hariSewa, double biaya) {
        return hitungHarga(hariSewa) + hitungBiaya(biaya);
    }
}