
package PBO9_pertemuan10.No2;
interface DataUniversitas {
    void tampilkanInformasi();
}
public class DataUniv implements DataUniversitas{
    private final String nama = "Universitas Suryakancana";
    private final String alamat = "Pasir Gede";
    private final String telepon = "08123-3210-3123";
    private final String provinsi = "Java Barat";
    private final String negara = "Indonesia";
    
      @Override
    public void tampilkanInformasi() {
        System.out.println("------------------------------------------");
        System.out.println("         Data Universitas Cianjur         ");
        System.out.println("------------------------------------------");
        System.out.printf("%-18s : %s\n", "Nama Universitas", nama);
        System.out.printf("%-18s : %s\n", "Alamat", alamat);
        System.out.printf("%-18s : %s\n", "Telepon", telepon);
        System.out.printf("%-18s : %s\n", "Provinsi", provinsi);
        System.out.printf("%-18s : %s\n", "Negara", negara);
        System.out.println("------------------------------------------");
    }
}
