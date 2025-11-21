package todo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame {

    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField taskField;
    private JButton addButton, deleteButton;
    private TaskManager taskManager;

    public ToDoApp() {

        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // List Model + TaskManager
        listModel = new DefaultListModel<>();
        taskManager = new TaskManager(listModel);

        // UI Components
        taskList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        taskField = new JTextField();

        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        // Buttons Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1, 2));
        panel.add(addButton);
        panel.add(deleteButton);

        // Adding components to frame
        add(taskField, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // ADD Task Action
        addButton.addActionListener(e -> {
            taskManager.addTask(taskField.getText());
            taskField.setText("");
        });

        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();

            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Please select a task to delete!");
                return;
            }

            // STEP 1: Highlight red
            taskList.setSelectionBackground(Color.RED);
            taskList.setSelectionForeground(Color.WHITE);

            // STEP 2: Wait 300ms and delete
            Timer timer = new Timer(3000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent evt) {

                    // Reset colors
                    taskList.setSelectionBackground(UIManager.getColor("List.selectionBackground"));
                    taskList.setSelectionForeground(UIManager.getColor("List.selectionForeground"));

                    // Perform delete
                    taskManager.deleteTask(index);
                    taskList.clearSelection();
                    taskList.updateUI();

                    ((Timer) evt.getSource()).stop();
                }
            });

            timer.setRepeats(false);
            timer.start();
        });
          }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ToDoApp().setVisible(true));
    }
}