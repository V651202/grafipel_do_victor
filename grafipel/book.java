package grafipel;

import java.awt.print.Book;

public class book implements publication {
    private String title;
    private String author;
    private int totalOfPages;
    private int actualPage;
    private boolean open;
    private String reader;


    // Constructor
    public book(String title, String author, int totalOfPages, String reader) {
        this.title = title;
        this.author = author;
        this.totalOfPages = totalOfPages;
        this.actualPage = 0;
        this.open = false;
        this.reader = reader;
    }

    // Getter & Setter
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getTotalOfPages() {
        return this.totalOfPages;
    }

    public void setTotalOfPages(int totalOfPages) {
        this.totalOfPages = totalOfPages;
    }

    public int getActualPage() {
        return this.actualPage;
    }

    public void setActualPage(int actualPage) {
        this.actualPage = actualPage;
    }

    public boolean isOpen() {
        return this.open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    // Methods
    public String details() {
        return "book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", totalOfPages=" + totalOfPages +
                ", actualPage=" + actualPage +
                ", open=" + open +
                ", reader='" + reader + '\'' +
                '}';
    }

    // Override Methods
    @Override
    public void open() {
        this.setOpen(true);
    }

    @Override
    public void close() {
        this.setOpen(false);
    }

    public void flip(int p) {
        if (p <= this.getTotalOfPages() && isOpen()) {
            this.setActualPage(p);
        } else if (!isOpen()) {
            System.out.println("Livro está fechado! Primeiro abrá-o");
        } else {
            System.out.println("Número de Páginas Incorretas!");
        }
    }

    @Override
    public void nextPage() {
        this.actualPage++;
    }

    @Override
    public void previousPage() {
        this.actualPage--;
    }
}
