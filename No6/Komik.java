
package PBO9_pertemuan10.No6;

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
    }

   
    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "KOMIK | " + getJudul() + 
               " | Penulis: " + getPenulis() + 
               " | Jumlah Halaman: " + jumlahHalaman;
    }
}
