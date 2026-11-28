public abstract class LibraryItem {
    private String id;
    private String title;

    LibraryItem(String id, String title)
    {
        this.id=id;
        this.title=title;
    }

    String getId()
    {
        return id;
    }

    String getTitle()
    {
        return title;
    }

    abstract double getFineRate();
}
