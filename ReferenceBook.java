public class ReferenceBook extends LibraryItem{
    private String author;

    ReferenceBook(String id, String title, String author)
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
        return 0.0;
    }

    @Override 
    public String getType()
    {
        return "REFERENCE";
    }
}
