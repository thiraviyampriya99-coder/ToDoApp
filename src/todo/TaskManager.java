package todo;

import javax.swing.DefaultListModel;

public class TaskManager {

    private DefaultListModel<String> listModel;

    public TaskManager(DefaultListModel<String> listModel) {
        this.listModel = listModel;
    }

    // Add Task
    public void addTask(String task) {
        if (task.trim().isEmpty()) return;
        listModel.addElement(task);
    }

    // Delete Task
    public void deleteTask(int index) {
        if (index >= 0) {
            listModel.remove(index);
        }
    }
}
