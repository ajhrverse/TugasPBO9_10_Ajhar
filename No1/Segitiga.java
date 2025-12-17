package PBO9_pertemuan10.No1;

public class Segitiga extends Bentuk{
    double alas;
    double tinggi;
    
    @Override
    public void luas(){
        double hasil;
        hasil = 0.5 * alas *  tinggi;
        System.out.println("Luas segitiga adalah : "+ hasil);
    }
}