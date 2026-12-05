public class Magazine extends LibraryItem
{
    private int issueNumber;
    public Magazine(String title, int issueNumber)
    {
        super(title);
        this.issueNumber = issueNumber;
    }

    public int getLoanPeriodDays() {
        return 7;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public String getType() {
        return "Magazine";
    }

}
