public class Restaurant {
  
    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    public static byte id = 0;

    public Restaurant() {
        nama_makanan = new String[10];
        harga_makanan = new double[10];
        stok = new int[10];
    }

    public void tambahMenuMakanan(String nama, double harga, int stok) {
        this.nama_makanan[id] = nama;
        this.harga_makanan[id] = harga;
        this.stok[id] = stok;
    }

    public void tampilMenuMakanan() {
        for (int i = 0; i <= id; i++) {
            if (!isOutOfStock(i)) {
                System.out.println(nama_makanan[i] + "[" + stok[i] + "]" + "\tRp. " + harga_makanan[i]);
            }
        }
    }

    public boolean isOutOfStock(int id) {
        if (stok[id] == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void nextId() {
        id++;
    }
   
    public void pesanMenu(String nama, int jumlahPesan) {
        boolean ditemukan = false;
       
        for (int i = 0; i <= id; i++) {
            if (nama_makanan[i].equalsIgnoreCase(nama)) {
                ditemukan = true;

             
                if (stok[i] >= jumlahPesan) {
                    stok[i] -= jumlahPesan; 
                    System.out.println("Pesanan " + nama + " sebanyak " + jumlahPesan + " porsi BERHASIL.");
                    System.out.println("Sisa stok: " + stok[i]);
                } else {
                    System.out.println("Pesanan " + nama + " GAGAL. Stok tidak mencukupi (Sisa: " + stok[i] + ")");
                }
                break; 
            }
        }

        if (!ditemukan) {
            System.out.println("Maaf, menu " + nama + " tidak ditemukan.");
        }
    }
}