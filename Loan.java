public class Loan {
    private Member member;
    private LibraryItem item;
    private int borrowDay;

    public Loan(Member member, LibraryItem item, int borrowDay)
    {
        this.member=member;
        this.item=item;
        this.borrowDay=borrowDay;
    }

    public Member getMember()
    {
        return member;
    }

    public LibraryItem getItem()
    {
        return item;
    }

    public int getBorrowDay()
    {
        return borrowDay;
    }

    
}
