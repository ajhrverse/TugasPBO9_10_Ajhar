
package PBO9_pertemuan10.No3;

public class Main {
    public static void main(String[] args) {
        Produk p = new Produk("the one step", "ajhrvers");
        Komik k = new Komik(400, "Naruto", "Masashi Kishimoto");
        Games g = new Games(7, "GTA V", "Rockstar");
        p.InfoProduk();
        k.InfoProduk();
        g.InfoProduk();
    }
}
