
package PBO9_pertemuan10.No6;


public class Main {
    public static void main(String[] args) {
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto", 200);
        Games game1 = new Games("Elden Ring", "Hidetaka Miyazaki", 100);

        System.out.println("=== DAFTAR PRODUK ===");
        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}
