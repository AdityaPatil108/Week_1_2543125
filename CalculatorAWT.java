import java.awt.*;
import java.awt.event.*;

public class CalculatorAWT extends Frame implements ActionListener {

    TextField tf;
    Button b1, b2, b3, b4, b5;
    double a = 0, b = 0, result = 0;
    int operator = 0;

    CalculatorAWT() {

	setSize(300, 250);
        setLayout(null);
        setVisible(true);

        tf = new TextField();
        tf.setBounds(50, 50, 200, 30);
        add(tf);

        b1 = new Button("+");
        b2 = new Button("-");
        b3 = new Button("*");
        b4 = new Button("/");
        b5 = new Button("=");

        b1.setBounds(50, 100, 50, 40);
        b2.setBounds(110, 100, 50, 40);
        b3.setBounds(170, 100, 50, 40);
        b4.setBounds(50, 160, 50, 40);
        b5.setBounds(110, 160, 110, 40);

        add(b1); add(b2); add(b3); add(b4); add(b5);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            a = Double.parseDouble(tf.getText());
            operator = 1;
            tf.setText("");
        }
        if (e.getSource() == b2) {
            a = Double.parseDouble(tf.getText());
            operator = 2;
            tf.setText("");
        }
        if (e.getSource() == b3) {
            a = Double.parseDouble(tf.getText());
            operator = 3;
            tf.setText("");
        }
        if (e.getSource() == b4) {
            a = Double.parseDouble(tf.getText());
            operator = 4;
            tf.setText("");
        }
        if (e.getSource() == b5) {
            b = Double.parseDouble(tf.getText());

            if (operator == 1)
                result = a + b;
            else if (operator == 2)
                result = a - b;
            else if (operator == 3)
                result = a * b;
            else if (operator == 4)
                result = a / b;

            tf.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new CalculatorAWT();
    }
}
