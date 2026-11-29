import java.time.Duration;
import java.time.Instant;

public class Running {
    private Instant startTime;
    private Instant endTime;
    public Goal goal;
    public int breakTime = 0;
    private Boolean running = false;

    //Initializes when the user starts a task and runs the startTask method using the goal's information
    public Running(Goal goal) {
        this.goal = goal;
        running = true;
        breakTime = (goal.getDurationInMinutes() * 60) / goal.getAmountOfBreaks();
        startTask(goal);
    }

    //Starts the task
    public final void startTask(Goal goal) {
        startTime = Instant.now();
        endTime = startTime.plus(Duration.ofMinutes(goal.getDurationInMinutes()));
        running = true;
        do {
            Duration left = timeLeft();
            long hours = left.toHours();
            int minutes = left.toMinutesPart();
            int seconds = left.toSecondsPart();

            System.out.printf("Time left: %02d:%02d:%02d%n", hours, minutes, seconds);
            if (hours == 0 && minutes == 0 && seconds == 0) {
                running = false;
                goal.setCompleted();
                continue;
            }
            try {
                Thread.sleep(breakTime * 1000);  //stops the program until the next notification interval

            } catch (Exception e) {
                e.printStackTrace();
            }
        } while (running);
    }

    //this method displays how much time is left in a task at this very moment
    public Duration timeLeft() {  
        Duration remaining = Duration.between(Instant.now(), endTime);
        return remaining.isNegative() ? Duration.ZERO : remaining;
    }
}