public class Book extends LibraryItem implements Borrowable{
    private String author;

    Book(String id, String title, String author)
    {
        super(id, title);
        this.author=author;
    }

    public String getAuthor()
    {
        return author;
    }

    @Override
    public double getFineRate()
    {
        return 2.0;
    }

    @Override 
    public String getType()
    {
        return "BOOK";
    }
}
