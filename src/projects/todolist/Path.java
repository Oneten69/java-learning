package projects.todolist;

public enum Path {
    PATH("src/projects/todolist/TaskManager.txt");
    public final String path;
    Path(String path) {
        this.path = path;
    }
    public String value() {
        return path;
    }
}
