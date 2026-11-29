import java.time.Duration;
import java.time.Instant;

public class Running {
    //  create a class that goes while the user is logged in
    Instant startTime;
    Instant endTime;
    Goal goal;
    Boolean running = false;

    public Running(Goal goal) {
        this.goal = goal;
        running = true;
        startTask(goal);
    }

    public void startTask(Goal goal) {
        startTime = Instant.now();
        endTime = startTime.plus(Duration.ofMinutes(goal.getDurationInMinutes()));
        IO.println(timeLeft());
    }
    public Duration timeLeft() {
        Duration remaining = Duration.between(Instant.now(), endTime);
        return remaining.isNegative() ? Duration.ZERO : remaining;
    }
}