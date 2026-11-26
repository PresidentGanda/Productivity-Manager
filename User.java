import java.util.ArrayList;

public class User {
    public String name;
    public ArrayList<Goal> goals = new ArrayList<>();
    
    public User (String name, Goal goal) {
         this.name = name;
         goals.add(goal);
    }

    public String getName() {
        return name;
    }
}