public class Peminjaman {

    public void pinjamBuku(Anggota anggota, Buku buku) {

        if (buku.getStok() > 0) {
            buku.kurangiStok();
            anggota.tambahPinjam(); // Sudah benar: hanya dijalankan jika stok masih ada.
            System.out.println(anggota.getNama() + " meminjam '" + buku.getJudul() + "'");
        } else {
            System.out.println("Maaf, buku '" + buku.getJudul() + "' tidak dapat dipinjam karena stok habis.");
        }

    }
}