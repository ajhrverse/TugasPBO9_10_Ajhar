
package PBO9_pertemuan10.No7;

public class Main {
    public static void main(String[] args) {
        Kendaraan k1 = new Kendaraan();
        k1.model = "MPV";
        k1.informasi();
        Mobil m1 = new Mobil();
        m1.nama = "Toyota";
        m1.jenis = "Pickup Truck";
        m1.model = "MPV";
        m1.informasi();
        Pesawat p1 = new Pesawat();
        p1.nama = "Airbus A320";
        p1.jenis = "Komersial";
        p1.model = "tahun 2015";
        p1.informasi();
        KapalLaut kp1 = new KapalLaut();
        kp1.nama = "Dewa ruci";
        kp1.jenis = "Kapal Laut militer";
        kp1.model = "Warship";
        kp1.informasi();
    }
}
