import java.util.*;

public class Main {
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
                        System.out.println("OK fine "+printDouble(f));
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