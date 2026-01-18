package tasknest;

public class PersonalTask extends Task {

    public PersonalTask(String title) {
        super(title);
    }

    @Override
    public String getInfo() {
        return "[Personal] " + super.getInfo();
    }

    @Override
    public String toString() {
        return (isDone ? "✔ " : "○ ") + "[Personal] " + title;
    }
}
