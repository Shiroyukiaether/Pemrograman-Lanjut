public class bidangDuaDimensi {
    protected String nama;

    public bidangDuaDimensi(String nama) {
        this.nama = nama;
    }

    public void info() {
        System.out.println("Nama bidang dua dimensi: " + this.nama);
    }

    public void luas() {
        
    }
}

class bujurSangkar extends bidangDuaDimensi {
    private double sisi;

    public bujurSangkar(String nama, double sisi) {
        super(nama);
        this.sisi = sisi;
    }

    @Override
    public void luas() {
        double luas = sisi * sisi;
        System.out.println("Luas " + this.nama + " adalah: " + luas);
    }
}

class Lingkaran extends bidangDuaDimensi {
    private double radius;

    public Lingkaran(String nama, double radius) {
        super(nama);
        this.radius = radius;
    }

    @Override
    public void luas() {
        double luas = Math.PI * radius * radius;
        System.out.println("Luas " + this.nama + " adalah: " + luas);
    }
}
