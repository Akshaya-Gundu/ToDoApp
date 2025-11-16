import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ToDoApp extends JFrame {

    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField inputField;
    private JLabel messageLabel;

    public ToDoApp() {
        setTitle("To-Do List");
        setSize(450, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(220, 235, 255)); // light blue background

        JLabel heading = new JLabel("ToDo List");
        heading.setBounds(180, 15, 150, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        add(heading);

        inputField = new JTextField();
        inputField.setBounds(40, 70, 260, 40);
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(inputField);

        JButton addButton = new JButton("+");
        addButton.setBounds(310, 70, 60, 40);
        addButton.setBackground(new Color(0, 180, 0));
        addButton.setForeground(Color.white);
        addButton.setFont(new Font("Arial", Font.BOLD, 28));
        add(addButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(40, 115, 300, 25);
        messageLabel.setForeground(new Color(0, 150, 0));
        messageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(messageLabel);

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 18));

        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBounds(40, 150, 350, 350);
        add(scrollPane);

        // Add Task
        addButton.addActionListener(e -> {
            String task = inputField.getText().trim();
            if (!task.isEmpty()) {
                listModel.addElement(task + "  [Pending]");
                inputField.setText("");

                messageLabel.setText("Todo item created successfully.");
            }
        });

        // Right-click Menu (Edit + Delete)
        JPopupMenu popupMenu = new JPopupMenu();

        JMenuItem editItem = new JMenuItem("Edit");
        JMenuItem deleteItem = new JMenuItem("Delete");

        popupMenu.add(editItem);
        popupMenu.add(deleteItem);

        taskList.setComponentPopupMenu(popupMenu);

        // Edit Task
        editItem.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                String newTask = JOptionPane.showInputDialog(this, "Edit task:", 
                        listModel.get(index));
                if (newTask != null && !newTask.isBlank()) {
                    listModel.set(index, newTask + "  [Pending]");
                }
            }
        });

        // Delete Task
        deleteItem.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                listModel.remove(index);
            }
        });

        // Mark as completed on double-click
        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.getSelectedIndex();
                    if (index != -1) {
                        String task = listModel.get(index);

                        // Strike-through style
                        String completedTask = "<html><strike>" + task.replace(" [Pending]", "") + "</strike>  [Completed]</html>";

                        listModel.set(index, completedTask);
                    }
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}
