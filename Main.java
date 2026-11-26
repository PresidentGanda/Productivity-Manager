import java.util.ArrayList;

public class Main {
    public static ArrayList<User> users = new ArrayList<>();
    public static void main (String[] args) {
        IO.println("Welcome to Productivity Manager!");
        String name = IO.readln("What is your name?\n");
        boolean found = false;
        for (int i = 0; i < users.size(); i++) {
            if ((users.get(i)).getName().equals("name")) {
                found = true;
            }
        }

        if (found) {
            IO.println("Welcome back " + name + ", what do you want to work on today?");
            boolean waiting = true;
            do {
                IO.println("New task? type \"new\"");
                IO.println("Old work? type \"old\"");
                String response = IO.readln("\n");
                switch (response) {
                    case "new" -> {
                        //get time horizon and task name and create new Goal
                        waiting = false;
                    }
                    case "old" -> {
                        String currentGoal = IO.readln("What is the name of the goal you want to work towards today?\n");
                        waiting = false;
                    }
                    default -> {
                        IO.println("Please type one of the options listed.");
                    }
                }
            } while (waiting);
        } else {
            //dont need switch case, just ask what their goal is and create new user
        }
    }
}