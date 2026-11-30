public class Goal {
    private final int durationInMinutes;
    private final String task;
    private boolean completed = false;
    private int amountOfBreaks = 0;

    //creates a goal using the users inputted task name and time horizon
    public Goal(int durationInMinutes, String task) {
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

}