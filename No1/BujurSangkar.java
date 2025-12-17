package PBO9_pertemuan10.No1;

public class BujurSangkar extends Bentuk{
double sisi;
    
    @Override
    public void luas(){
        double hasil;
        hasil = sisi * sisi;
        System.out.println("Luas bujur sangkar adalah : " + hasil);
    }
}