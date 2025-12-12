import java.util.Scanner;

public class Perpustakaan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] daftarBuku = {
            "1. Pemrograman Java Dasar",
            "2. Struktur Data & Algoritma",
            "3. Jaringan Komputer",
            "4. Basis Data Lanjut",
            "5. Sistem Operasi"
        };

        boolean running = true;

        while (running) {
            System.out.println("===== APLIKASI PERPUSTAKAAN =====");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("===== DAFTAR BUKU =====");
                    for (String buku : daftarBuku) {
                        System.out.println(buku);
                    }
                    break;

                case 2:
                    System.out.println("===== PINJAM BUKU =====");
                    for (String buku : daftarBuku) {
                        System.out.println(buku);
                    }
                    System.out.print("Pilih nomor buku: ");
                    int pilihBuku = input.nextInt();

                    if (pilihBuku >= 1 && pilihBuku <= daftarBuku.length) {
                        System.out.println("Buku berhasil dipinjam!");
                    } else {
                        System.out.println("Nomor buku tidak valid!");
                    }
                    break;

                case 3:
                    System.out.println("===== KEMBALIKAN BUKU =====");
                    System.out.println("Buku berhasil dikembalikan!");
                    break;

                case 4:
                    System.out.println("Keluar dari program...");
                    running = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}
