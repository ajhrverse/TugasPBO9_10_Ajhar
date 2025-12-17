package PBO9_pertemuan10.No1;

public class Lingkaran extends Bentuk{
    
   double phi = 3.14;
   double jari_jari;
   
   @Override
   public void luas(){
       double hasil;
       hasil = phi * (jari_jari * 2);
       System.out.println("luas lingkaran adalah : "+ hasil);
   }

}