public class LatihanMobil {
    private String merk;
    private String warna;
    private int kecepatan;

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public int getKecepatan() {
        return kecepatan;
    }

    public void setKecepatan(int kecepatan) {
        if (kecepatan >= 0) {
            this.kecepatan = kecepatan;
        } else {
            System.out.println("Dududu, Max Verstappen!");
        }
    }

    public void tambahKecepatan(int increment) {
        if (increment > 0) {
            this.kecepatan += increment;
        } else {
            System.out.println("Gabisa dong");
        }
    }

    public void kurangiKecepatan(int decrement) {
        if (decrement > 0) {
            this.kecepatan -= decrement;
            if (this.kecepatan < 0) {
                this.kecepatan = 0;
            }
        } else {
            System.out.println("Gabisa dong");
        }
    }

    public void berhenti() {
        this.kecepatan = 0;
    }
}