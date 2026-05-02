import module java.base;
import module java.desktop;

import java.util.List;

public class Screen {

  public void main() {
    var frame = createFrame();

    frame.setVisible(true);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  }

  public static JFrame createFrame() {
    List<String> buttonLabels = List.of("one", "two");

    JFrame frame = new JFrame();
    frame.setLayout(new FlowLayout());
    frame.setSize(800, 600);

    buttonLabels.forEach(label -> {
      var button = new JButton();
      button.setText(label);
      frame.add(button);
    });
    return frame;
  }
}