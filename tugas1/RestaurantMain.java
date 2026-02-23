public class RestaurantMain {
    public static void main(String[] args) {
        Restaurant menu = new Restaurant();

        menu.tambahMenuMakanan("Bala-Bala", 1000, 20);
        Restaurant.nextId();
        menu.tambahMenuMakanan("Gehu", 2000, 20);
        Restaurant.nextId();
        menu.tambahMenuMakanan("Tahu", 2000, 10);
        Restaurant.nextId();
        menu.tambahMenuMakanan("Molen", 2500, 20);
        
        System.out.println("=== DAFTAR MENU AWAL ===");
        menu.tampilMenuMakanan();
        
        System.out.println("\n=== TES PESANAN ===");

        menu.pesanMenu("Bala-Bala", 10);
        
        menu.pesanMenu("Tahu", 20);
        
        System.out.println("\n=== DAFTAR MENU SETELAH ORDER ===");

        menu.tampilMenuMakanan();
    }
}