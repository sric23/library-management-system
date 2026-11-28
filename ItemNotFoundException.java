public class ItemNotFoundException extends Exception{
    public ItemNotFoundException(String id)
    {
        super("item "+id+" not found");
    }
}
