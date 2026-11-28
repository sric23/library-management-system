import java.util.*;

public abstract class Member {
    private String id;
    private String name;

    private List<Loan> currLoans = new ArrayList<>();

    Member(String id, String name)
    {
        this.id=id;
        this.name=name;
    }

    public String getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public List<Loan> getCurrLoans()
    {
        return currLoans;
    }

    public void removeLoan(Loan loan)
    {
        currLoans.remove(loan);
    }

    public void addLoan(Loan loan)
    {
        currLoans.add(loan);
    }

    abstract int getMaxItems();

    abstract int getLoanPeriod();
}
