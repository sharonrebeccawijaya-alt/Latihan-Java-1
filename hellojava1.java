// //belajar print
// public class hellojava1 {
//     public static void main(String[] args) { 
//         System.out.println("hello world, apa kabar?"); 
//         System.out.println("baik ga?"); //ln untuk tulisannya agar mau enter kebawah
//     } }

// //belajar buat variabel
// public class hellojava1 {
// public static void main(String[] args) {
//     String nama = "Rebecca" ;
//     int umur =18;
//     System.out.println("halo " + nama+ " "+ "umur saya " + umur);
//     System.out.println (nama.length());\
//     System.out.println(nama.substring(0,1));
// }}

//Belajar buat program interaktif INPUT USER
import java.util.Scanner;

public class hellojava1 {
    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            System.out.println("Siapa nama anda?");
            String nama= s.nextLine(); // nextline untuk string

            System.out.println("Berapa Umurmu?");
            int umur= s.nextInt(); //next int untuk angka

            System.out.println("Angkatan berapa?");
            int angkatan= s.nextInt();
            s.nextLine();

            System.out.println("Dari prodi apa?");
            String prodi=s.nextLine();

            System.out.println("==== DATA LENGKAP ====");
            System.out.println("Nama:"+nama);
            System.out.println("umur:"+umur);
            System.out.println("angkatan:"+angkatan);
            System.out.println("prodi:"+prodi);

            //Kondisi 1: Jika umurnya lebih dari 18 tahun dewasa. Kurang dari 18 muda.
            if (umur > 18) {
                System.out.println("Status umur: Dewasa");
            } else {
                System.out.println("Status umur: Muda");
            }

            // kondisi 2: kalau umur lebih dari 22 dan angkatan lebih dari 2025 adalah mahasiswa semester in Danger. selain itu aman.
            if (umur > 22 && angkatan > 2025) {
                System.out.println("Status mahasiswa: Semester in Danger");
            } else {
                System.out.println("Status mahasiswa: Aman");
            }
            System.out.println("\nSelamat Belajar Java, " + nama + 
                ". Di umur kamu yang ke " + umur + " tahun!");


            }
    }
    
}
// lanjutan tugas tambahkan angkatan dan prodi. untuk outputnya ada 2 conditiion.
//Kondisi 1: Jika umurnya lebih dari 18 tahun dewasa. Kurang dari 18 muda.
// kondisi 2: kalau umur lebih dari 22 dan angkatan lebih dari 2025 adalah mahasiswa semester in Danger. selain itu aman.

// belajar Jenis2 class (belum selesai)
