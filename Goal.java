public class Goal {
    public int days;
    public int hoursPer;  //put time horizon in format int. use try catch to ensure that they get it right
    public String task;

    public Goal (int days, int hoursPer, String task) {
        this.days = days;
        this.hoursPer = hoursPer;
        this.task = task;
    }

    public int getDays() {
        return days;
    }

    public int getHours() {
        return hoursPer;
    }

    public String getTask() {
        return task;
    }

    public boolean taskNameEquals(String name) {
        return name.equals(task);
    }

    
    public boolean equals(Object o) {
        if (o instanceof Goal g) {
            if (g.getTask().equals(task)
                && g.getDays() == days && g.getHours() == hoursPer ) {
                return true;
            }
        }
        return false;
    }
}