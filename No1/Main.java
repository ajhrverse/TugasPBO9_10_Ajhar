package PBO9_pertemuan10.No1;

public class Main{
    public static void main(String[] args) {
        Bentuk bk = new Bentuk();
        bk.luas();
        BujurSangkar bs = new BujurSangkar();
        bs.sisi = 2;
        bs.luas();
        Lingkaran lk = new Lingkaran();
        lk.jari_jari = 4;
        lk.luas();
        PersegiPanjang pp = new PersegiPanjang();
        pp.lebar = 4;
        pp.panjang = 5;
        pp.luas();
        Segitiga sg = new Segitiga();
        sg.alas = 2;
        sg.tinggi = 4;
        sg.luas();
    }
}