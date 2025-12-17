package PBO9_pertemuan10.No1;

public class PersegiPanjang extends Bentuk{
     
    @Override
    public void luas(){
        double hasil;
        hasil = panjang * lebar;
        System.out.println("Luas persegi panjang adalah : "+ hasil);
    }
}