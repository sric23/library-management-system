import java.util.*;

public class Main {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        LibraryManagement lm=new LibraryManagement();

        while(sc.hasNextLine())
        {
            String line=sc.nextLine().trim();
            String[]parts=line.split("\\|");
            String cmd=parts[0].toUpperCase();

            try
            {
                switch(cmd)
                {
                    case "ADD_BOOK"->
                    {
                        lm.addBook(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                    }
                    case "ADD_MAGAZINE"->
                    {
                        lm.addMagazine(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                    }
                    case "ADD_REFERENCE"->
                    {
                        lm.addReference(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                    }
                    case "ADD_MEMBER"->
                    {
                        lm.addMember(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                    }
                    case "BORROW"->
                    {
                        int x=lm.borrow(parts[1], parts[2]);
                        System.out.println("OK due on day "+x);
                    }
                    case "RETURN"->
                    {
                        double f=lm.returnItem(parts[1]);
                        if(f==0)
                        {
                            System.out.println("OK fine 0");
                        }
                        else
                        {
                            System.out.println("OK fine "+f);
                        }
                    }
                    case "ADVANCE"->
                    {
                        lm.advanceDays(Integer.parseInt(parts[1]));
                        System.out.println("OK today is day "+lm.getCurrDay());
                    }
                    case "SEARCH"->
                    {
                        lm.search(parts[1]);
                    }
                    case "LOANS"->
                    {
                        lm.listLoans(parts[1]);
                    }
                    case "OVERDUE"->
                    {
                        lm.listOverdue();
                    }
                    case "INVENTORY"->
                    {
                        lm.listInventory();
                    }
                }
            }
            catch(Exception e)
            {
                System.out.println("ERROR "+e.getMessage());
            }
        }

        sc.close();
    }
}