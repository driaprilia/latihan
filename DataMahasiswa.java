import java.util.Scanner;

public class DataMahasiswa {
    public static void main(String[] args) {
        String nama, prodi;
        int tanggalLahir;
        double ipk;

        Scanner sc = new Scanner(System.in);

        System.out.println("DATA MAHASISWA");
        System.out.print("Nama: " );
            nama = sc.nextLine();
        System.out.print("Prodi: ");
            prodi = sc.nextLine();
        System.out.print("Tanggal Lahir: ");
            tanggalLahir = sc.nextInt();
        System.out.print("IPK: ");
            ipk = sc.nextDouble();
            
        System.out.println("-----------------");
        System.out.println("Nama: " + nama);
        System.out.println("Prodi: " + prodi);
        System.out.println("Tanggal Lahir: " + tanggalLahir);
        System.out.println("IPK: " + ipk);

        sc.close();
    }
}
