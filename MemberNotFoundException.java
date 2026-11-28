public class MemberNotFoundException extends Exception{
    public MemberNotFoundException(String id)
    {
        super("member "+id+" not found");
    }
}
