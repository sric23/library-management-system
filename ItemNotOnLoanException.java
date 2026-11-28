public class ItemNotOnLoanException extends Exception{
    public ItemNotOnLoanException(String id)
    {
        super(id+" is not on loan");
    }
}
