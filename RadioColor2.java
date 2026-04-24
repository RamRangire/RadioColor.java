
import java.awt.*;
import java.awt.event.*;

public class RadioColor2 extends Frame implements ActionListener {

    Checkbox r1, r2, r3;
    Button btn;
    Panel panel;

    RadioColor2()
        setTitle("Color Change - Button");

        r1 = new Checkbox("Red");
        r2 = new Checkbox("Green");
        r3 = new Checkbox("Blue");

        btn = new Button("Change Color");

        CheckGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        panel = new Panel();
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));

        panel.add(r1);
        panel.add(r2);
        panel.add(r3);
        panel.add(btn);

        btn.addActionListener(this);

        add(panel);

        setSize(300, 200);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (r1.isSelected())
            panel.setBackground(Color.RED);
        else if (r2.isSelected())
            panel.setBackground(Color.GREEN);
        else if (r3.isSelected())
            panel.setBackground(Color.BLUE);
    }

    public static void main(String[] args) {
        new RadioColor2();
    }
}