public class LibraryException extends Exception
{
//This single exception type is thrown whenever a library rule is broken, for example:
//    • Borrowing an item that is already out
//    • A member who is already at their limit trying to borrow more
//    • Returning an item the member does not actually hold
//    • Borrowing or returning an id that does not exist
    public LibraryException(String message)
    {
        super(message);
    }
}
