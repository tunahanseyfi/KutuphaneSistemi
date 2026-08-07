public class Book {
    private String title;
    private String author;
    private int pageCount;

    public Book(String title, String author, int pageCount) {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPageCount() { return pageCount; }

    
    public String toFileString() {
        return title + "," + author + "," + pageCount;
    }

    
    public String toString() {
        return "Kitap: " + title + " | Yazar: " + author + " | Sayfa Sayısı: " + pageCount;
    }
}