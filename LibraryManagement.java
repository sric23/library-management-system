import java.util.*;

public class LibraryManagement {
    private int currDay;
    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private List<Loan> loansPresent;

    private static String printDouble(double f)
    {
        if(f<=0)
        {
            return "0";
        }
        if(f==Math.floor(f))
        {
            return Long.toString((long)f);
        }
        return Double.toString(f);
    }

    public LibraryManagement()
    {
        this.currDay=0;
        this.catalog=new HashMap<>();
        this.members=new HashMap<>();
        this.loansPresent=new ArrayList<>();
    }

    public int getCurrDay()
    {
        return currDay;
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

    public void addMember(String id, String name, String type)
    {
        type=type.toUpperCase();
        switch(type)
        {
            case "STUDENT":
                members.put(id, new Student(id, name));
                break;
            
            case "STAFF":
                members.put(id, new Staff(id, name));
                break;
                
            case "FACULTY":
                members.put(id, new Faculty(id, name));
                break;
        }
    }

    public int borrow(String memberId, String itemId) throws ItemNotFoundException, MemberNotFoundException, ItemNotAvailableException, BorrowLimitExceededException
    {
        boolean itemFound=catalog.containsKey(itemId);
        if(!itemFound)
        {
            throw new ItemNotFoundException(itemId);
        }
        boolean memFound=members.containsKey(memberId);
        if(!memFound)
        {
            throw new MemberNotFoundException(memberId);
        }

        LibraryItem i=catalog.get(itemId);
        Member m=members.get(memberId);
        if(!(i instanceof Borrowable))
        {
            throw new ItemNotAvailableException(itemId+" cannot be borrowed");
        }

        boolean onLoan=false;
        for(Loan l:loansPresent)
        {
            if(((l.getItem()).getId()).equals(itemId))
            {
                onLoan=true;
                break;
            }
        }

        if(onLoan)
        {
            throw new ItemNotAvailableException(itemId+" is on loan");
        }

        if(m.getMaxItems()<=m.getCurrLoans().size())
        {
            throw new BorrowLimitExceededException(memberId+" has reached the limit of "+m.getMaxItems());
        }
        
        Loan x=new Loan(m, i, currDay);
        m.addLoan(x);
        loansPresent.add(x);
        return x.getDueDate();
    }

    public double returnItem(String itemId) throws ItemNotFoundException, ItemNotOnLoanException
    {
        boolean itemFound=catalog.containsKey(itemId);
        if(!itemFound)
        {
            throw new ItemNotFoundException(itemId);
        }

        boolean onLoan=false;
        Loan y=null;
        for(Loan l:loansPresent)
        {
            if(((l.getItem()).getId()).equals(itemId))
            {
                y=l;
                onLoan=true;
                break;
            }
        }
        if(!onLoan)
        {
            throw new ItemNotOnLoanException(itemId);
        }

        Member m=y.getMember();
        double fee=y.getFine(currDay);
        m.removeLoan(y);
        loansPresent.remove(y);
        return fee;
    }

    public void advanceDays(int days)
    {
        currDay+=days;
    }

    public void search(String text)
    {
        String t=text.toUpperCase();
        List<LibraryItem>ans=new ArrayList<>();
        for(LibraryItem i:catalog.values())
        {
            String title=i.getTitle();
            if(title.toUpperCase().contains(t))
            {
                ans.add(i);
            }
        }
        if(ans.isEmpty())
        {
            System.out.println("NONE");
        }
        else
        {
            ans.sort(Comparator.comparing(LibraryItem::getTitle));
            for(LibraryItem i:ans)
            {
                String title=i.getTitle();
                System.out.println(i.getId()+"|"+i.getType()+"|"+title);
            }
        }
    }

    public void listLoans(String memberId) throws MemberNotFoundException
    {
        boolean memFound=members.containsKey(memberId);
        if(!memFound)
        {
            throw new MemberNotFoundException(memberId);
        }
        Member m=members.get(memberId);
        //does not sort og!!
        List<Loan>l=new ArrayList<>(m.getCurrLoans());
        if(l.isEmpty())
        {
            System.out.println("NONE");
        }
        else
        {
            l.sort(Comparator.comparing(Loan::getDueDate).thenComparing(loan->loan.getItem().getId()));
            for(Loan x:l)
            {
                LibraryItem i=x.getItem();
                System.out.println(i.getId()+"|"+i.getTitle()+"|"+x.getDueDate());
            }
        }
    }

    public void listOverdue()
    {
        List<Loan>l=new ArrayList<>();
        for(Loan x:loansPresent)
        {
            if(x.getDaysLate(currDay)>0)
            {
                l.add(x);
            }
        }
        if(l.isEmpty())
        {
            System.out.println("NONE");
        }
        else
        {
            //- instead of reversed!!!
            l.sort(Comparator.comparing((Loan x)-> -x.getDaysLate(currDay)).thenComparing(x->x.getItem().getId()));
            for(Loan x:l)
            {
                LibraryItem i=x.getItem();
                System.out.println(i.getId()+"|"+x.getMember().getId()+"|"+x.getDaysLate(currDay)+"|"+printDouble(x.getFine(currDay)));
            }
        }
    }

    public void listInventory()
    {
        if(catalog.isEmpty())
        {
            System.out.println("NONE");
        }
        else
        {
            List<LibraryItem>l=new ArrayList<>(catalog.values());
            l.sort(Comparator.comparing(LibraryItem::getId));
            for(LibraryItem i:l)
            {
                String status="";
                if(!(i instanceof Borrowable))
                {
                    status="NOT_BORROWABLE";
                }
                else
                {
                    String memId=null;
                    for(Loan x:loansPresent)
                    {
                        if(x.getItem().getId().equals(i.getId()))
                        {
                            memId=x.getMember().getId();
                            break;
                        }
                    }
                    if(memId!=null)
                    {
                        status="ON_LOAN|"+memId;
                    }
                    else
                    {
                        status="AVAILABLE";
                    }
                }
                System.out.println(i.getId()+"|"+i.getType()+"|"+status);
            }
        }
    }
}
