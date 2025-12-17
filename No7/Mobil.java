
package PBO9_pertemuan10.No7;

public class Mobil extends Kendaraan{
    String nama;
    String jenis;
    
    @Override
    public void informasi(){
        System.out.println("Nama Pesawat : "+ nama);
        System.out.println("Jenis Pesawat : "+ jenis);
    }
}
