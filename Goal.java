public class Goal {
    public int durationInMinutes;  //put time horizon in format int. use try catch to ensure that they get it right
    public String task;
    public boolean completed = false;
    public int amountOfBreaks = 0;

    public Goal (int durationInMinutes, String task) {
        this.durationInMinutes = durationInMinutes;
        this.task = task;
    }


    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public String getTask() {
        return task;
    }

    public boolean taskNameEquals(String name) {
        return name.equals(task);
    }

    public void setCompleted() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setBreaks(int b) {
        amountOfBreaks = b;
    }

    public int getAmountOfBreaks() {
        return amountOfBreaks;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Goal g) {
            if (g.getTask().equals(task)
                && g.getDurationInMinutes() == durationInMinutes) {
                return true;
            }
        }
        return false;
    }
}