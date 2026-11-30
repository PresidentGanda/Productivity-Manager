# Productivity-Manager
This app allows the user to set their tasks and available time for the day in order to keep them on track with their work.

Problem:
The problem that I struggle with is focus and productivity while doing tasks that aren't entirely engaging.

My Commits:
1. I made the Main, User, and Goal files with the outline for what each class would do.
2. I updated my code in the Main method to search for the user with the name inputted at the beginning and began coding what would happen if they weren't found. I also added the Running class, which executes whenever the user begins a task.
3. I updated some of the wording and logic in the Main method to better fit daily usage of the app.
4. Used the Running and Main classes to create a loop for the app that runs tasks for the inputted duration and closes when the user is finished.
5. Debugged some of the loops features to make closing easier and added more to the Running loop, including a feature that allows the user to input the amount of reminders they will get throughout the duration of their task.

How it Works: 
The Productivity Manager runs in the terminal. When you start the program using the Main method, you are prompted to give your name. For multiple users who may be working together, there is an option to add multiple users. After you input your name and a task that you would like to complete, retyping your name will give you access to all of the tasks that are saved to your user profile. Through this, you can create more tasks, or begin old ones by typing either "new" or "old" when prompted. Once the user chooses to begin a task, they will input the amount of reminders that they would like to receive throughout the task's duration and type the name of the task that they want to begin.

Tech Stack:
The program was created using VS Code and uses Java to run and terminal to operate.

How to Run:
The code necessary for the program to run lies in the Running, Main, User, and Goal files. In order to run it yourself, you must download these and open them in the same folder using a source code editor. Although there are other code editors you could use, I download Microsoft VS Code to create this program. All commands that the user needs to run the program are prompted as it runs and the command that is used to start it in the terminal is "java Main". Before running the program, ensure that all files are compiled using "javac" and then file name (for example "javac Main.java"). If you wish to close the program during a task, press ctrl-c.

Demo:
https://youtu.be/A_5OGlXT6yA
