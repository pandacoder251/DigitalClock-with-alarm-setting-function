import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DigitalClockWithAlarm extends JFrame {
    private JLabel timeLabel;
    private SimpleDateFormat timeFormat;
    private SimpleDateFormat alarmFormat;

    private DefaultListModel<String> alarmListModel; // stores alarms
    private JList<String> alarmList;

    public DigitalClockWithAlarm() {
        // --- Window setup ---
        setTitle("Digital Clock with Alarms");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Clock display ---
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 40));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(timeLabel, BorderLayout.NORTH);

        timeFormat = new SimpleDateFormat("HH:mm:ss");
        alarmFormat = new SimpleDateFormat("HH:mm");

        // --- Alarm list ---
        alarmListModel = new DefaultListModel<>();
        alarmList = new JList<>(alarmListModel);
        JScrollPane scrollPane = new JScrollPane(alarmList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Alarms"));
        add(scrollPane, BorderLayout.CENTER);

        // --- Alarm input controls ---
        JPanel inputPanel = new JPanel();
        JTextField alarmField = new JTextField(8);
        JButton addButton = new JButton("Add Alarm");
        JButton removeButton = new JButton("Remove Selected");

        inputPanel.add(new JLabel("Alarm (HH:mm):"));
        inputPanel.add(alarmField);
        inputPanel.add(addButton);
        inputPanel.add(removeButton);
        add(inputPanel, BorderLayout.SOUTH);

        // Add alarm button logic
        addButton.addActionListener(e -> {
            String alarmText = alarmField.getText().trim();
            if (!alarmText.isEmpty()) {
                if (isValidTime(alarmText)) {
                    alarmListModel.addElement(alarmText);
                    alarmField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Invalid time format! Use HH:mm (e.g. 07:30, 19:05)",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Remove selected alarm
        removeButton.addActionListener(e -> {
            int selectedIndex = alarmList.getSelectedIndex();
            if (selectedIndex != -1) {
                alarmListModel.remove(selectedIndex);
            }
        });

        // --- Swing Timer for updating clock + checking alarms ---
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
            updateClock();
            checkAlarms();
        });
        timer.start();

        // Initial update
        updateClock();
    }

    // Update the clock label
    private void updateClock() {
        Calendar now = Calendar.getInstance();
        String timeStr = timeFormat.format(now.getTime());
        timeLabel.setText(timeStr);
    }

    // Check alarms against current time
    private void checkAlarms() {
        Calendar now = Calendar.getInstance();
        String currentHHmm = alarmFormat.format(now.getTime()); // HH:mm only

        for (int i = 0; i < alarmListModel.size(); i++) {
            String alarmTime = alarmListModel.getElementAt(i);
            if (alarmTime.equals(currentHHmm)) {
                Toolkit.getDefaultToolkit().beep();
                JOptionPane.showMessageDialog(this,
                        "⏰ Alarm! Time is " + alarmTime,
                        "Alarm",
                        JOptionPane.INFORMATION_MESSAGE);
                // remove after trigger (or keep if you want repeating alarms)
                alarmListModel.remove(i);
                break;
            }
        }
    }

    // Validate user input for HH:mm format
    private boolean isValidTime(String time) {
        try {
            alarmFormat.setLenient(false);
            alarmFormat.parse(time);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DigitalClockWithAlarm().setVisible(true);
        });
    }
}
