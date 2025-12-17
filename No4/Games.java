
package PBO9_pertemuan10.No4;


class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "GAMES | " + super.getInfoProduk() + ", Waktu Main: " + waktuMain + " Jam";
    }
}