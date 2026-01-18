package tasknest;

public abstract class Task {

    protected String title;
    protected boolean isDone;

    public Task(String title) {
        this.title = title;
        this.isDone = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return isDone;
    }

    public void finish() {
        isDone = true;
    }

    public String getStatus() {
        return isDone ? "Selesai" : "Belum Selesai";
    }

    public String getInfo() {
        return title + " - " + getStatus();
    }

    @Override
    public String toString() {
        return (isDone ? "✔ " : "○ ") + title;
    }
}
