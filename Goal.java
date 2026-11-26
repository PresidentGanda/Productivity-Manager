public class Goal {
    public int days;
    public int hoursPer;  //put time horizon in format int. use try catch to ensure that they get it right
    public String task;

    public Goal (int days, int hoursPer, String task) {
        this.days = days;
        this.hoursPer = hoursPer;
        this.task = task;
    }
}