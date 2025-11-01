package executable;



import view.MainWindow;
import javax.swing.SwingUtilities;

public class executable {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainWindow().setVisible(true);
            }
        });
    }
}