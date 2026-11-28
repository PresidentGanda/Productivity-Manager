import java.time.Instant;
import java.time.Duration;

public class Running {
    //  create a class that goes while the user is logged in
    Instant startTime;
    Instant endTime;
    Goal goal;

    public Running(Goal goal) {
        this.goal = goal;
    }

    public void startTask() {
        startTime = Instant.now();
        endTime = startTime.plus(Duration.ofMinutes(goal.getDurationInMinutes()));
    }
    public Duration timeLeft() {
        
    }
}