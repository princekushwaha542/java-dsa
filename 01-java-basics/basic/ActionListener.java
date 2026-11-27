import java.awt.*;
import java.awt.event.*;

class AWTExample extends Frame implements ActionListener {

    Button b;
    Label l;

    AWTExample() {
        b = new Button("Click Me");
        l = new Label("Welcome to Java");

        b.setBounds(100, 100, 100, 30);
        l.setBounds(100, 150, 150, 30);

        add(b);
        add(l);

        b.addActionListener(this);

        setSize(300, 300);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        l.setText("Button Clicked!");
    }

    public static void main(String[] args) {
        new AWTExample();
    }
}