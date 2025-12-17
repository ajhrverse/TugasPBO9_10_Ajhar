
package PBO9_pertemuan10.No3;

public class Games extends Produk{
      int waktuMain;

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

      @Override
    void InfoProduk() {
        System.out.println("Game: " + judul + " | Developer: " + penulis +
                           " | Waktu Main: " + waktuMain + " jam");
    }
}
