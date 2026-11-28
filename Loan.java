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

    public int getDueDate()
    {
        return borrowDay+member.getLoanPeriod();
    }

    public int getDaysLate(int curr)
    {
        return Math.max(0, curr-getDueDate());
    }

    public double getFine(int curr)
    {
        return getDaysLate(curr)*item.getFineRate();
    }
}
