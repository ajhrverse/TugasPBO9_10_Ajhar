
package PBO9_pertemuan10.No3;

public class Produk {
  String judul;
    String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }   
    
    void InfoProduk(){
        System.out.println("Judul buku : "+ judul);
        System.out.println("Penulis buku : "+penulis );
    }
}
