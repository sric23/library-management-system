public class Magazine extends LibraryItem implements Borrowable{
    private String issue;

    Magazine(String id, String title, String issue)
    {
        super(id, title);
        this.issue=issue;
    }

    public String getIssue()
    {
        return issue;
    }

    @Override
    public double getFineRate()
    {
        return 1.0;
    }

    @Override 
    public String getType()
    {
        return "MAGAZINE";
    }
}