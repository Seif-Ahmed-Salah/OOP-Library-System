public class DVD extends LibraryItem
{
    private int runtimeMinutes;
    public DVD(String title,int runtimeMinutes)
    {
        super(title);
        if(runtimeMinutes<=0)
        {
            throw new IllegalArgumentException("Invalid Runtime Minutes");
        }
        this.runtimeMinutes=runtimeMinutes;
    }

    public int getLoanPeriodDays()
    {
        return 3;
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes)
    {
        if (runtimeMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Invalid Runtime Minutes"
            );
        }

        this.runtimeMinutes = runtimeMinutes;
    }

    public String getType()
    {
        return "DVD";
    }
}
