
package PBO9_pertemuan10.No3;

public class Komik extends Produk{
      int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

      @Override
    void InfoProduk() {
        System.out.println("Komik: " + judul + " | Penulis: " + penulis +
                           " | Halaman: " + jumlahHalaman);
    }
}
