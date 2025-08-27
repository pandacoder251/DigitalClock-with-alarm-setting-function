import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DigitalClock extends JFrame {
    private JLabel timeLabel;
    private SimpleDateFormat timeFormat;

    public DigitalClock() {
        // Window setup
        setTitle("Digital Clock");
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Time label
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 40));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(timeLabel, BorderLayout.CENTER);

        // Formatter for HH:mm:ss
        timeFormat = new SimpleDateFormat("HH:mm:ss");

        // Swing Timer updates every 1000 ms
        Timer timer = new Timer(1000, e -> updateClock());
        timer.start();

        // Initial update
        updateClock();
    }

    private void updateClock() {
        Calendar now = Calendar.getInstance();
        String timeStr = timeFormat.format(now.getTime());
        timeLabel.setText(timeStr);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DigitalClock().setVisible(true);
        });
    }
}
