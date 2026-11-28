import java.util.*;

public class LibraryManagement {
    private int currDay;
    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private List<Loan> loansPresent;

    public LibraryManagement()
    {
        this.currDay=0;
        this.catalog=new HashMap<>();
        this.members=new HashMap<>();
        this.loansPresent=new ArrayList<>();
    }

    public void addBook(String id, String title, String author)
    {
        catalog.put(id, new Book(id, title, author));
    }

    public void addMagazine(String id, String title, String issue)
    {
        catalog.put(id, new Magazine(id, title, issue));
    }

    public void addReference(String id, String title, String author)
    {
        catalog.put(id, new ReferenceBook(id, title, author));
    }
    
}

