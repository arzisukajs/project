public class Main_FIXED {
    public static void main(String[] args) {
        Buku buku = new Buku("Algoritma Pemrograman", 1); // stok cuma 1
        Anggota andi = new Anggota("Andi");
        Anggota budi = new Anggota("Budi");

        Peminjaman transaksi = new Peminjaman();

        System.out.println("Stok awal '" + buku.getJudul() + "': " + buku.getStok());
        System.out.println();

        transaksi.pinjamBuku(andi, buku); // Berhasil, stok menjadi 0
        transaksi.pinjamBuku(budi, buku); // BUG TERLIHAT DI SINI: seharusnya gagal karena stok habis, tetapi jumlah pinjaman Budi tetap bertambah akibat bug di class Peminjaman.

        System.out.println();
        System.out.println("=== Hasil Akhir ===");
        System.out.println("Stok akhir: " + buku.getStok());
        System.out.println("Jumlah pinjam Andi: " + andi.getJumlahPinjam());
        System.out.println("Jumlah pinjam Budi: " + budi.getJumlahPinjam()
                + "  <-- Seharusnya 0, tetapi menjadi 1 karena bug pada method pinjamBuku().");
    }
}