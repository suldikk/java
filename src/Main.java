import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

public class Main {
    private final DefaultListModel<String> taskModel = new DefaultListModel<>();
    private final JList<String> taskList = new JList<>(taskModel);
    private final JTextField taskField = new JTextField();

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new Main().createWindow());
    }

    private void createWindow() {
        JFrame frame = new JFrame("To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(420, 320));
        frame.setLocationRelativeTo(null);

        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton addButton = new JButton("\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c");
        JButton deleteButton = new JButton("\u0423\u0434\u0430\u043b\u0438\u0442\u044c");

        addButton.addActionListener(event -> addTask());
        deleteButton.addActionListener(event -> deleteSelectedTask());
        taskField.addActionListener(event -> addTask());

        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        inputPanel.add(new JLabel("\u041d\u043e\u0432\u0430\u044f \u0437\u0430\u0434\u0430\u0447\u0430:"), BorderLayout.NORTH);
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        buttonPanel.add(deleteButton);

        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("\u0421\u043f\u0438\u0441\u043e\u043a \u0437\u0430\u0434\u0430\u0447"));

        JPanel mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.pack();
        frame.setVisible(true);
    }

    private void addTask() {
        String task = taskField.getText().trim();

        if (task.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u0437\u0430\u0434\u0430\u0447\u0443.",
                    "\u041f\u0443\u0441\u0442\u043e\u0435 \u043f\u043e\u043b\u0435",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        taskModel.addElement(task);
        taskField.setText("");
        taskField.requestFocusInWindow();
    }

    private void deleteSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(
                    null,
                    "\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0437\u0430\u0434\u0430\u0447\u0443 \u0434\u043b\u044f \u0443\u0434\u0430\u043b\u0435\u043d\u0438\u044f.",
                    "\u0417\u0430\u0434\u0430\u0447\u0430 \u043d\u0435 \u0432\u044b\u0431\u0440\u0430\u043d\u0430",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        taskModel.remove(selectedIndex);
    }
}
