import java.util.ArrayList;

public class Main {
    public static ArrayList<User> users = new ArrayList<>();
    public static void main (String[] args) {
        boolean on = true;
        IO.println("Type \"close\" at any String input to quit.");
        while (on) {
            String name = IO.readln("What is your name?\n");
            if (name.toLowerCase().equals("close")) {
                    on = false;
                    continue;
                }
            boolean found = false;
            int location = 0;
            for (int i = 0; i < users.size(); i++) {  //searches the arraylist for an existing user and sets their location
                if ((users.get(i)).getName().equals(name)) {
                    found = true;
                    location = i;
                }
            }

            if (found) {
                IO.println("Welcome back " + name + ", what else do you want to work on today?");
                boolean waitingForResponse = true;
                do {
                    IO.println("New task? type \"new\"");
                    IO.println("Want to start a task? type \"old\"");
                    String response = IO.readln("");
                    switch (response) {
                        case "close" -> {
                            on = false;
                            waitingForResponse = false;
                            continue;
                        }
                        case "new" -> {  //creates a new goal for the user
                            String goalText = IO.readln("What task do you want to accomplish?\n");
                            if (goalText.toLowerCase().equals("close")) {
                                on = false;
                                waitingForResponse = false;
                                continue;
                            }
                            boolean waitingForInt = true;
                            int minutes = 0;
                            while (waitingForInt) {
                                try {
                                    minutes = Integer.parseInt(IO.readln("How long would you like to work on it today? (in minutes)\n"));
                                    waitingForInt = false;
                                } catch (Exception e) {
                                    IO.println("Enter a number.");
                                }
                            }
                            users.get(location).addGoal(new Goal(minutes, goalText));
                            waitingForResponse = false;
                        }
                        case "old" -> {
                            if (users.get(location).allTasksComplete()) {
                                IO.println("All tasks complete for this user.");
                                waitingForResponse = false;
                                continue;
                            }
                            int stops = 0;
                            IO.println("Once you start a task, you cannot exit until the timer expires.");
                                IO.println("Type \"postpone\" now to delay starting the task.");
                                String postponeOrTimerText = 
IO.readln("Otherwise, enter a number for the amount of reminders you would like to receive.\n");
                                if (postponeOrTimerText.toLowerCase().equals("close")) {
                                    on = false;
                                    waitingForResponse = false;
                                    continue;
                                }
                                if (postponeOrTimerText.equals("postpone")) {
                                    waitingForResponse = false;
                                    continue;
                                } else {
                                    boolean waitingForTimerInt = true;
                                    while (waitingForTimerInt) {
                                        try {
                                            stops = Integer.parseInt(postponeOrTimerText);
                                            waitingForTimerInt = false;
                                        } catch (Exception e) {
                                            postponeOrTimerText = IO.readln("Please enter an int for the amount of reminders you want.\n");
                                        }
                                    }
                                }
                            boolean foundGoalName = false;
                            while (!foundGoalName) {
                                try {
                                    String currentGoalName = IO.readln("What is the name of the task you want to work on? \n");
                                    if (currentGoalName.toLowerCase().equals("close")) {
                                        on = false;
                                        foundGoalName = true;
                                        waitingForResponse = false;
                                        continue;
                                    }
                                    if (users.get(location).checkGoalWithName(currentGoalName)) {
                                        foundGoalName = true;
                                        Goal input = users.get(location).findGoalWithName(currentGoalName);
                                        if (input.isCompleted()) {
                                            foundGoalName = false;
                                            throw new Exception("Task already completed.");
                                        }
                                        input.setBreaks(stops);
                                        Running taskStarted = new Running(input);
                                        //start the task with running class
                                    } else {
                                        throw new Exception("Couldn't find task with that name, try again");
                                    }
                                } catch (Exception e) {
                                    IO.println(e);
                                }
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
                if (goalText.toLowerCase().equals("close")) {
                    on = false;
                    continue;
                }
                boolean waitingForInt = true;
                int minutes = 0;
                while (waitingForInt) {
                    try {
                        minutes = Integer.parseInt(IO.readln("How long would you like to work on it today? (in minutes)\n"));
                        waitingForInt = false;
                    } catch (Exception e) {
                        IO.println("Enter a number.");
                    }
                }
                users.add(new User(name, new Goal(minutes, goalText)));
            }
        }
    }
}