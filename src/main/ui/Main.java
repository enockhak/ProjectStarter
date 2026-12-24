package ui;

import javax.swing.SwingUtilities;
import model.Event;
import model.EventLog;

// Starts the Credit Score Simulator graphical user interface.
@ca.ubc.cs.ExcludeFromJacocoGeneratedReport
public class Main {

    // EFFECTS: schedules creation of the GUI on Swing's event-dispatch thread
    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            for (Event event : EventLog.getInstance()) {
                System.out.println(event);
            }
        }));
        SwingUtilities.invokeLater(CreditScoreGUI::new);
    }
}
