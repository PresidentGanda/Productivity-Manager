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

    public void addGoal(Goal goal) {
        goals.add(goal);
    }

    public boolean allTasksComplete() {
        for (int i = 0; i < goals.size(); i++) {
            if (!goals.get(i).isCompleted()) {
                return false;
            }
        }
        return true;
    }

    public Goal findGoalWithName(String task) {
        for (int i = 0; i < goals.size(); i++) {
            if (goals.get(i).taskNameEquals(task)) return goals.get(i);
        }
        return null;
    }

    public boolean checkGoalWithName(String task) {
        for (int i = 0; i < goals.size(); i++) {
            if (goals.get(i).taskNameEquals(task)) return true;
        }
        return false;
    }
}