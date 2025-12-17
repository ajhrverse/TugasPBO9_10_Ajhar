
package PBO9_pertemuan10.No7;

public class Pesawat extends Kendaraan{
    String nama;
    String jenis;
    
    @Override
     public void informasi(){
        System.out.println("Nama Mobil : "+ nama);
        System.out.println("Jenis Mobil : "+ jenis);
    }
}
