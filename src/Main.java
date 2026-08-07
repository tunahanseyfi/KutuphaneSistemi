import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== KÜTÜPHANE YÖNETİM SİSTEMİ =====");
            System.out.println("1. Kitap Ekle");
            System.out.println("2. Kitapları Listele");
            System.out.println("3. Kitap Ara");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminiz (1-4): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Kitap Adı: ");
                    String title = scanner.nextLine();
                    System.out.print("Yazar Adı: ");
                    String author = scanner.nextLine();
                    System.out.print("Sayfa Sayısı: ");
                    int pages = scanner.nextInt();
                    scanner.nextLine();

                    manager.addBook(new Book(title, author, pages));
                    break;

                case 2:
                    manager.listBooks();
                    break;

                case 3:
                    System.out.print("Aranacak kitap adı veya yazar: ");
                    String query = scanner.nextLine();
                    manager.searchBook(query);
                    break;

                case 4:
                    System.out.println("Çıkış yapılıyor. İyi günler!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Geçersiz seçim! Lütfen tekrar deneyin.");
            }
        }
    }
}