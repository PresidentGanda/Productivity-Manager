import java.util.ArrayList;

public class Main {
    public static ArrayList<User> users = new ArrayList<>();
    public static void main (String[] args) {
        IO.println("Welcome to Productivity Manager!");
        String name = IO.readln("What is your name?\n");
        boolean found = false;
        int location = 0;
        for (int i = 0; i < users.size(); i++) {  //searches the arraylist for an existing user and sets their location
            if ((users.get(i)).getName().equals("name")) {
                found = true;
                location = i;
            }
        }

        if (found) {
            IO.println("Welcome back " + name + ", what do you want to work on today?");
            boolean waitingForResponse = true;
            do {
                IO.println("New task? type \"new\"");
                IO.println("Old work? type \"old\"");
                String response = IO.readln("\n");
                switch (response) {
                    case "new" -> {  //creates a new goal for the user
                        String goalText = IO.readln("What task do you want to accomplish?\n");
                        boolean waitingForInt = true;
                        int days = 0;
                        while (waitingForInt) {
                            try {
                                days = Integer.parseInt(IO.readln("How many days do you have to work on this?"));
                                waitingForInt = false;
                            } catch (Exception e) {
                                IO.println("Enter a number");
                            }
                        }
                        waitingForInt = true;
                        int hours = 0;
                        while (waitingForInt) {
                            try {
                                hours = Integer.parseInt(IO.readln("How long would you like to work on it per day?"));
                                waitingForInt = false;
                            } catch (Exception e) {
                                IO.println("Enter a number");
                            }
                        }
                        users.get(location).addGoal(new Goal(days, hours, goalText));
                        waitingForResponse = false;
                    }
                    case "old" -> {
                        try {
                            String currentGoalName = IO.readln("What is the name of the goal you want to work towards today?\n");
                            if (users.get(location).findGoalWithName(currentGoalName)) {
                                //  start the task with running class
                            } else {
                                throw new Exception("Couldn't find goal with that name");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        waitingForResponse = false;
                    }
                    default -> {
                        response = IO.readln("Please type one of the options listed.\n");
                    }
                }
            } while (waitingForResponse);
        } else {  //creates a new user
            String goalText = IO.readln("What task do you want to accomplish?\n");
            boolean waitingForInt = true;
            int days = 0;
            while (waitingForInt) {
                try {
                    days = Integer.parseInt(IO.readln("How many days do you have to work on this?"));
                    waitingForInt = false;
                } catch (Exception e) {
                    IO.println("Enter a number");
                }
            }
            waitingForInt = true;
            int hours = 0;
            while (waitingForInt) {
                try {
                    hours = Integer.parseInt(IO.readln("How long would you like to work on it per day?"));
                    waitingForInt = false;
                } catch (Exception e) {
                    IO.println("Enter a number");
                }
            }
            users.add(new User(name, new Goal(days, hours, goalText)));
        }
    }
}