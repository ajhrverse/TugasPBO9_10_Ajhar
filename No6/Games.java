
package PBO9_pertemuan10.No6;


class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis); 
        this.waktuMain = waktuMain;
    }

    
    public void setWaktuMain(int waktuMain) {
        this.waktuMain = waktuMain;
    }

    public int getWaktuMain() {
        return waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "GAMES | " + getJudul() + 
               " | Developer: " + getPenulis() + 
               " | Waktu Main: " + waktuMain + " Jam";
    }
}

