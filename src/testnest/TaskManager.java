package tasknest;

import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Belum ada tugas.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).getInfo());
        }
    }

    public void finishTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).finish();
        }
    }
}
