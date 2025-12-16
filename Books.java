package LibraryManagementSystem;

public class Books {
    private String id;
    private String title;
    private String author;
    private boolean isAvailable;

    public Books(String id, String title, String author, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = available;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return id + " - " + title + " by " + author + (isAvailable ? " [Available]" : " [Borrowed]");
    }
}