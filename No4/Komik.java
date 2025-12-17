
package PBO9_pertemuan10.No4;

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        // Karena 'judul' dan 'penulis' bersifat protected, 
        // subclass bisa mengaksesnya langsung jika diperlukan.
        return "KOMIK | " + super.getInfoProduk() + ", Jumlah Halaman: " + jumlahHalaman;
    }
}
