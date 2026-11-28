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
}

