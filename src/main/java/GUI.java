import javax.swing.*;
import java.awt.*;

public class GUI {
    void close(Frame frame) {
        if (frame != null) {
            frame.dispose();
        }
    }

    void drawFrame(JFrame frame, int x, int y) {
        frame.pack();
        frame.setLocation(x, y);
        frame.setVisible(true);
    }
}
