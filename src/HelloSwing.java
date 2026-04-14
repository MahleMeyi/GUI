import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HelloSwing{
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Hello Swing");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Top panel (label + text field + add button)
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter a name");
        JTextField textField = new JTextField(15);
        JButton addButton = new JButton("Add");

        topPanel.add(label);
        topPanel.add(textField);
        topPanel.add(addButton);

        // Center area (text area inside scroll pane)
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Bottom panel (Count + Clear buttons)
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        JButton countButton = new JButton("Count");
        JButton clearButton = new JButton("Clear");

        bottomPanel.add(countButton);
        bottomPanel.add(clearButton);

        // Add components to frame
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // 🔹 Button Actions

        // Add button
        addButton.addActionListener(e -> {
            String name = textField.getText();
            if (!name.isEmpty()) {
                textArea.append(name + "\n");
                textField.setText("");
            }
        });

        // Count button
        countButton.addActionListener(e -> {
            String text = textArea.getText();
            int lines = text.isEmpty() ? 0 : text.split("\n").length;
            JOptionPane.showMessageDialog(frame, "Total names: " + lines);
        });

        // Clear button
        clearButton.addActionListener(e -> textArea.setText(""));

        // Make visible
        frame.setVisible(true);
    }
}