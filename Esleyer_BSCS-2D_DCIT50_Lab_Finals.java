import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

abstract class AbstractTask {
    private String taskId;
    private String taskName;
    private String taskDescription;

    public AbstractTask() {}

    public AbstractTask(String taskId, String taskName, String taskDescription) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public abstract String getStatus();
    public abstract void setStatus(String status);
}

class Task extends AbstractTask {
    private String status;

    public Task(String taskId, String name, String desc) {
        super(taskId, name, desc);
        this.status = "NOT STARTED";
    }

    @Override
    public String getStatus() {
        return status;
    }

    @Override
    public void setStatus(String status) {
        if (status.equals("NOT STARTED") ||
            status.equals("ONGOING") ||
            status.equals("COMPLETED")) {
            this.status = status;
        }
    }
}

class TimedTask extends Task {
    private int estimatedMinutes;

    public TimedTask(String taskId, String name, String desc, int minutes) {
        super(taskId, name, desc);
        this.estimatedMinutes = minutes;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public void setEstimatedMinutes(int estimatedMinutes) {
        this.estimatedMinutes = estimatedMinutes;
    }
}

class TaskManager {
    private ArrayList<AbstractTask> tasks = new ArrayList<>();
    private int counter = 1;

    public String generateTaskId() {
        return String.format("TASK-%03d", counter++);
    }

    public void addTask(AbstractTask task) {
        tasks.add(task);
    }

    public ArrayList<AbstractTask> getTasks() {
        return tasks;
    }
}

class TaskForm extends JDialog {
    private JTextField txtName, txtMinutes;
    private JTextArea txtDesc;
    private JComboBox<String> cmbStatus;

    public TaskForm(JFrame parent, TaskManager manager, Runnable refreshTable) {
        super(parent, "Add Task", true);
        setLayout(new GridLayout(5, 2, 5, 5));

        txtName = new JTextField();
        txtDesc = new JTextArea(3, 20);
        txtMinutes = new JTextField();
        cmbStatus = new JComboBox<>(new String[]{
                "NOT STARTED", "ONGOING", "COMPLETED"
        });

        add(new JLabel("Task Name:"));
        add(txtName);

        add(new JLabel("Description:"));
        add(new JScrollPane(txtDesc));

        add(new JLabel("Estimated Minutes:"));
        add(txtMinutes);

        add(new JLabel("Status:"));
        add(cmbStatus);

        JButton btnSave = new JButton("Save Task");
        add(new JLabel());
        add(btnSave);

        btnSave.addActionListener(e -> {
            String name = txtName.getText().trim();

            if (name.length() < 3) {
                JOptionPane.showMessageDialog(this,
                        "Task name must be at least 3 characters.");
                return;
            }

            String id = manager.generateTaskId();
            String desc = txtDesc.getText();
            String status = cmbStatus.getSelectedItem().toString();

            AbstractTask task;

            if (!txtMinutes.getText().trim().isEmpty()) {
                try {
                    int minutes = Integer.parseInt(txtMinutes.getText());
                    task = new TimedTask(id, name, desc, minutes);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Estimated minutes must be a number.");
                    return;
                }
            } else {
                task = new Task(id, name, desc);
            }

            if (status.equals("COMPLETED")) {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Mark task as COMPLETED?",
                        "Confirm",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            task.setStatus(status);
            manager.addTask(task);
            refreshTable.run();
            dispose();
        });

        pack();
        setLocationRelativeTo(parent);
    }
}

class MainWindow extends JFrame {
    private DefaultTableModel model;
    private JLabel lblCount;
    private TaskManager manager;

    public MainWindow(TaskManager manager) {
        this.manager = manager;

        setTitle("To-Do List Viewer");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"Task ID", "Task Name", "Description", "Status"}, 0
        );

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnAdd = new JButton("Add Task");
        lblCount = new JLabel("Total Tasks: 0");

        JPanel top = new JPanel(new BorderLayout());
        top.add(btnAdd, BorderLayout.WEST);
        top.add(lblCount, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);

        btnAdd.addActionListener(e -> {
            TaskForm form = new TaskForm(this, manager, this::refreshTable);
            form.setVisible(true);
        });
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (AbstractTask task : manager.getTasks()) {
            model.addRow(new Object[]{
                    task.getTaskId(),
                    task.getTaskName(),
                    task.getTaskDescription(),
                    task.getStatus()
            });
        }
        lblCount.setText("Total Tasks: " + manager.getTasks().size());
    }
}

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TaskManager manager = new TaskManager();
            new MainWindow(manager).setVisible(true);
        });
    }
}
