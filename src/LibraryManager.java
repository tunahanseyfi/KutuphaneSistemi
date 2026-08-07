import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private List<Book> books = new ArrayList<>();
    private final String FILE_NAME = "kitaplar.txt";

    public LibraryManager() {
        loadBooksFromFile(); 
    }

    public void addBook(Book book) {
        books.add(book);
        saveBooksToFile(); 
        System.out.println("✅ Kitap başarıyla eklendi!");
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("⚠️ Kütüphanede henüz kayıtlı kitap yok.");
            return;
        }
        System.out.println("\n--- KÜTÜPHANEDEKİ KİTAPLAR ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    public void searchBook(String query) {
        boolean found = false;
        System.out.println("\n--- ARAMA SONUÇLARI ---");
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(query.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ Aradığınız kriterlere uygun kitap bulunamadı.");
        }
    }

    private void saveBooksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Book book : books) {
                writer.write(book.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Dosyaya kaydederken hata oluştu: " + e.getMessage());
        }
    }

    private void loadBooksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String title = parts[0];
                    String author = parts[1];
                    int pageCount = Integer.parseInt(parts[2]);
                    books.add(new Book(title, author, pageCount));
                }
            }
        } catch (IOException e) {
            System.out.println("Dosya okunurken hata oluştu: " + e.getMessage());
        }
    }
}