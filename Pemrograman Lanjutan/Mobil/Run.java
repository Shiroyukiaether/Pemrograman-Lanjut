public class Run {
    public static void main(String[] args) {
        LatihanMobil mobil1 = new LatihanMobil();
        mobil1.setMerk("Ferrari");
        mobil1.setWarna("Merah");
        mobil1.setKecepatan(0);

        System.out.println("Merk Mobil: " + mobil1.getMerk());
        System.out.println("Warna Mobil: " + mobil1.getWarna());
        System.out.println("Kecepatan Awal: " + mobil1.getKecepatan() + " km/h");

        mobil1.tambahKecepatan(50);
        System.out.println("Kecepatan setelah ditambah: " + mobil1.getKecepatan() + " km/h");

        mobil1.kurangiKecepatan(20);
        System.out.println("Kecepatan setelah dikurangi: " + mobil1.getKecepatan() + " km/h");

        mobil1.berhenti();
        System.out.println("Kecepatan setelah berhenti: " + mobil1.getKecepatan() + " km/h");
    }
}
