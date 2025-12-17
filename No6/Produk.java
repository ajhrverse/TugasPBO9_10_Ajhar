
package PBO9_pertemuan10.No6;

abstract class Produk {
    private String judul;
    private String penulis;

   
    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}
