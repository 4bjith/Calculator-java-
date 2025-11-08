import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;

public class Calculator implements ActionListener {

    String oldValue;
    char operation;
    boolean isOperatorClicked = false;
    JFrame jf;
    JLabel disLabel;
    JButton sevenButton, eightButton, nineButton, fourButton, fiveButton, sixButton, threeButton, twoButton;
    JButton oneButton, dotButton, zeroButton, equalButton, plusButton, minusButton, multiButton, divButton, clearButton;

    public Calculator() {
        jf = new JFrame();

        jf.setTitle("CALCULATOR");
        jf.setLayout(null);
        jf.setSize(420, 560);
        jf.setLocation(300, 150);
        jf.getContentPane().setBackground(Color.BLACK);
        // jf.setBackground(Color.gray);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        disLabel = new JLabel();
        disLabel.setBounds(30, 30, 270, 60);
        disLabel.setBackground(Color.gray);
        disLabel.setOpaque(true);
        disLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        disLabel.setFont(new Font("Consolas", 20, 20));
        disLabel.setForeground(Color.black);
        jf.add(disLabel);

        clearButton = new JButton("C");
        Border border = new LineBorder(Color.BLACK, 0);
        clearButton.setBorder(border);
        clearButton.setOpaque(true);
        clearButton.setBounds(300, 30, 70, 60);
        clearButton.setBackground(Color.gray);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("Consolas", 20, 20));
        clearButton.addActionListener(this);
        jf.add(clearButton);

        // first row

        sevenButton = new JButton("7");
        sevenButton.setBounds(30, 110, 70, 70);
        sevenButton.setFont(new Font("Consolas", 20, 20));
        sevenButton.addActionListener(this);
        jf.add(sevenButton);

        eightButton = new JButton("8");
        eightButton.setBounds(120, 110, 70, 70);
        eightButton.setFont(new Font("Consolas", 20, 20));
        eightButton.addActionListener(this);
        jf.add(eightButton);

        nineButton = new JButton("9");
        nineButton.setBounds(210, 110, 70, 70);
        nineButton.setFont(new Font("Consolas", 20, 20));
        nineButton.addActionListener(this);
        jf.add(nineButton);

        divButton = new JButton("/");
        divButton.setBounds(300, 110, 70, 70);
        divButton.setFont(new Font("Consolas", 20, 20));
        divButton.addActionListener(this);

        jf.add(divButton);

        // second row
        fourButton = new JButton("4");
        fourButton.setBounds(30, 200, 70, 70);
        fourButton.setFont(new Font("Consolas", 20, 20));
        fourButton.addActionListener(this);
        jf.add(fourButton);

        fiveButton = new JButton("5");
        fiveButton.setBounds(120, 200, 70, 70);
        fiveButton.setFont(new Font("Consolas", 20, 20));
        fiveButton.addActionListener(this);
        jf.add(fiveButton);

        sixButton = new JButton("6");
        sixButton.setBounds(210, 200, 70, 70);
        sixButton.setFont(new Font("Consolas", 20, 20));
        sixButton.addActionListener(this);
        jf.add(sixButton);

        multiButton = new JButton("x");
        multiButton.setBounds(300, 200, 70, 70);
        multiButton.setFont(new Font("Consolas", 20, 20));
        multiButton.addActionListener(this);
        jf.add(multiButton);

        // third row
        oneButton = new JButton("1");
        oneButton.setBounds(30, 290, 70, 70);
        oneButton.setFont(new Font("Consolas", 20, 20));
        oneButton.addActionListener(this);
        jf.add(oneButton);

        twoButton = new JButton("2");
        twoButton.setBounds(120, 290, 70, 70);
        twoButton.setFont(new Font("Consolas", 20, 20));
        twoButton.addActionListener(this);
        jf.add(twoButton);

        threeButton = new JButton("3");
        threeButton.setBounds(210, 290, 70, 70);
        threeButton.setFont(new Font("Consolas", 20, 20));
        threeButton.addActionListener(this);
        jf.add(threeButton);

        minusButton = new JButton("-");
        minusButton.setBounds(300, 290, 70, 70);
        minusButton.setFont(new Font("Consolas", 20, 20));
        minusButton.addActionListener(this);
        jf.add(minusButton);

        // forth row

        dotButton = new JButton(".");
        dotButton.setBounds(30, 380, 70, 70);
        dotButton.setFont(new Font("Consolas", 20, 20));
        dotButton.addActionListener(this);
        jf.add(dotButton);

        zeroButton = new JButton("0");
        zeroButton.setBounds(120, 380, 70, 70);
        zeroButton.setFont(new Font("Consolas", 20, 20));
        zeroButton.addActionListener(this);
        jf.add(zeroButton);

        equalButton = new JButton("=");
        equalButton.setBounds(210, 380, 70, 70);
        equalButton.setFont(new Font("Consolas", 20, 20));
        equalButton.addActionListener(this);
        jf.add(equalButton);

        plusButton = new JButton("+");
        plusButton.setBounds(300, 380, 70, 70);
        plusButton.setFont(new Font("Consolas", 20, 20));
        plusButton.addActionListener(this);
        jf.add(plusButton);

        jf.setVisible(true);

    }

    public static void main(String[] args) {
        new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == sevenButton) {
            updateDisplay("7");
        } else if (e.getSource() == eightButton) {
            updateDisplay("8");
        } else if (e.getSource() == nineButton) {
            updateDisplay("9");
        } else if (e.getSource() == fourButton) {
            updateDisplay("4");
        } else if (e.getSource() == fiveButton) {
            updateDisplay("5");
        } else if (e.getSource() == sixButton) {
            updateDisplay("6");
        } else if (e.getSource() == threeButton) {
            updateDisplay("3");
        } else if (e.getSource() == twoButton) {
            updateDisplay("2");
        } else if (e.getSource() == oneButton) {
            updateDisplay("1");
        } else if (e.getSource() == zeroButton) {
            updateDisplay("0");
        } else if (e.getSource() == dotButton) {
            updateDisplay(".");
        } else if (e.getSource() == equalButton) {
            calculate();
            updateDisplay("");
            isOperatorClicked = true;
        } else if (e.getSource() == plusButton) {
            setOperation('+');
        } else if (e.getSource() == minusButton) {
            setOperation('-');
        } else if (e.getSource() == multiButton) {
            setOperation('x');
        } else if (e.getSource() == divButton) {
            setOperation('/');
        } else if (e.getSource() == clearButton) {
            disLabel.setText("");
            oldValue = "";
            operation = '\0';
        }
    }

    public void updateDisplay(String value) {
        if (isOperatorClicked) {
            disLabel.setText(value);
            isOperatorClicked = false;
        } else {
            disLabel.setText(disLabel.getText() + value);
        }
    }

    public void setOperation(char op) {
        oldValue = disLabel.getText();
        operation = op;
        isOperatorClicked = true;
    }

    public void calculate() {
        if (oldValue.isEmpty() || operation == '\0') {
            return;
        }

        float oldValueF = Float.parseFloat(oldValue);
        float newValueF = Float.parseFloat(disLabel.getText());
        float result = 0;
        switch (operation) {
            case '+':
                result = oldValueF + newValueF;
                break;
            case '-':
                result = oldValueF - newValueF;
                break;
            case 'x':
                result = oldValueF * newValueF;
                break;
            case '/':
                if (oldValueF != 0) {
                    result = oldValueF / newValueF;
                } else {
                    disLabel.setText("error");
                    return;
                }
                break;
        }
        disLabel.setText(String.valueOf(result));
        operation = '\0';
        // isOperatorClicked = true;
    }

}