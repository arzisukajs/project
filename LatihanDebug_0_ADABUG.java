public class LatihanDebug_0_ADABUG {
    public static void main(String[] args) {
        int[] stokBuku = {5, 3, 0, 8};
        String judul = null;

        for (int i = 0; i <= stokBuku.length; i++) {   // BUG: i <= stokBuku.length akan menyebabkan ArrayIndexOutOfBoundsException                 
            System.out.println("Stok ke-" + i + ": " + stokBuku[i]) // titik koma hilang
        }

        boolean stokHabis = false;
        if (stokHabis = true) {   // BUG: seharusnya menggunakan == untuk perbandingan, bukan = untuk assignment dan nilai stokHabis seharusnya diambil dari kondisi stokBuku[i] == 0                     
            System.out.println("Stok habis");
        } else {
            System.out.println("Stok tersedia");
        }

        System.out.println(judul.length());  // BONUS: akan NullPointerException
    }
}