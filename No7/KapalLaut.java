
package PBO9_pertemuan10.No7;

public class KapalLaut extends Kendaraan{
    String nama;
    String jenis;
    
    @Override
     public void informasi(){
        System.out.println("Nama KapalLaut : "+ nama);
        System.out.println("Jenis Kapal Laut : "+ jenis);
    }
}
