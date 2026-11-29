import java.time.Duration;
import java.time.Instant;

public class Running {
    //  create a class that goes while the user is logged in
    private Instant startTime;
    private Instant endTime;
    public Goal goal;
    public int breakTime = 0;
    private Boolean running = false;

    public Running(Goal goal) {
        this.goal = goal;
        running = true;
        breakTime = (goal.getDurationInMinutes() * 60) / goal.getAmountOfBreaks();
        startTask(goal);
    }

    public void startTask(Goal goal) {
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
                Thread.sleep(breakTime * 1000);

            } catch (Exception e) {
            }
        } while (running);  //use thread sleep to allow the user to time how long they want in between reminders
        


    }
    public Duration timeLeft() {
        Duration remaining = Duration.between(Instant.now(), endTime);
        return remaining.isNegative() ? Duration.ZERO : remaining;
    }
}