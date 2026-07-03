import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Buku> daftarBuku = new ArrayList<>();
        daftarBuku.add(new Buku("Pemrograman 2", 4));
        daftarBuku.add(new Buku("Matematika", 2));
        daftarBuku.add(new Buku("Dongeng", 3));
        

        // Simpan daftar buku ke file
        BukuFileIO.simpanKeFile(daftarBuku, "daftar_buku.txt");
    }
}