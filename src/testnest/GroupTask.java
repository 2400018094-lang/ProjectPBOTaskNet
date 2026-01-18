package tasknest;

public class GroupTask extends Task {

    private String groupName;

    public GroupTask(String title, String groupName) {
        super(title);
        this.groupName = groupName;
    }

    @Override
    public String getInfo() {
        return "[Group: " + groupName + "] " + super.getInfo();
    }

    @Override
    public String toString() {
        return (isDone ? "✔ " : "○ ") + title + " (Grup: " + groupName + ")";
    }
}
