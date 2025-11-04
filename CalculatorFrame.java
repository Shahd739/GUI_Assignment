import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class CalculatorFrame extends JFrame implements ActionListener{
    private JButton[] numberButtons;
    private JButton plusButton;
    private JButton multiButton;
    private JButton divButton;
    private JButton equalsButton;
    private JButton clearButton;
    private JButton clearEButton;
    private JTextField screenField;

    private int currentValue;
    private String lastOperator = "";

    

    CalculatorFrame(){
        setTitle("Calculator");
        GridBagConstraints layoutConst = null;
        setLayout(new GridBagLayout());
        numberButtons = new JButton[10];
        screenField = new JTextField(10);
        screenField.setEditable(false);
        screenField.setText("0");
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(10, 0, 10, 0);
        layoutConst.gridwidth = 3;
        layoutConst.gridx = 0;
        layoutConst.gridy = 0;
        add(screenField,layoutConst);
        for(int x = 0; x < 10; x++){
            numberButtons[x] = new JButton(Integer.toString(x));
            numberButtons[x].addActionListener(this);
            if (x != 0){
                // figure out how to set up the button grid
                int row = 3 - (x - 1) / 3;
                int col = (x - 1) % 3;
                layoutConst = new GridBagConstraints();
                layoutConst.insets = new Insets(0, 0, 0, 0);
                layoutConst.gridx = col;
                layoutConst.gridy = row;
                this.add(numberButtons[x], layoutConst);
            } else{
                // Zero goes on the bottom, as a freebie
                layoutConst = new GridBagConstraints();
                layoutConst.insets = new Insets(0, 0, 0, 0);
                layoutConst.gridx = 1;
                layoutConst.gridy = 4;
                this.add(numberButtons[x], layoutConst);
            }
        }

        // These were a pain to make look good, so I've helped you out.
        plusButton = new JButton("+");
        plusButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.gridx = 3;
        layoutConst.gridy = 1;
        this.add(plusButton, layoutConst);

        multiButton = new JButton("*");
        multiButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 3;
        layoutConst.gridy = 2;
        this.add(multiButton, layoutConst);

        divButton = new JButton("/");
        divButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 3;
        layoutConst.gridy = 3;
        this.add(divButton, layoutConst);

        equalsButton= new JButton("=");
        divButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 3;
        layoutConst.gridy = 4;
        this.add(equalsButton, layoutConst);

        clearButton= new JButton("c");
        divButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 0;
        layoutConst.gridy = 4;
        this.add(clearButton, layoutConst);

        clearEButton= new JButton("e");
        divButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 2;
        layoutConst.gridy = 4;
        this.add(clearEButton, layoutConst);
    }
    @Override
    public void actionPerformed(ActionEvent event) {
        // Check if it is one of the function buttons, 
        // if it isn't that means it is a number button,
        // and you can get the button's value from it's caption
        JButton sourceEvent = (JButton) event.getSource();

        for (int i = 0; i < 10; i++) {
            if (sourceEvent == numberButtons[i]) {
                String currentText = screenField.getText();
                if (currentText.equals("0")) {
                    screenField.setText(Integer.toString(i));
                } else {
                    screenField.setText(currentText + i);
                }
                return;
            }
        }

        if (sourceEvent == clearButton) {
            currentValue = 0;
            screenField.setText("0");
            lastOperator = "";
            return;
        }

        if (sourceEvent == clearEButton) {
            screenField.setText("0");
            return;
        }

        if (sourceEvent == plusButton || sourceEvent == multiButton || sourceEvent == divButton) {
            performPendingOperation();
            lastOperator = sourceEvent.getText();
            screenField.setText("0");
            return;
        }

        if (sourceEvent == equalsButton) {
            performPendingOperation();
            screenField.setText(Integer.toString(currentValue));
            lastOperator = "";
        }

    }

    private void performPendingOperation() {
        int inputValue = Integer.parseInt(screenField.getText());

        switch (lastOperator) {
            case "+":
                currentValue += inputValue;
                break;
            case "*":
                currentValue *= inputValue;
                break;
            case "/":
                if (inputValue == 0) {
                    JOptionPane.showMessageDialog(this, "Error: Division by zero is not allowed.");
                    return;
                }
                currentValue /= inputValue;
                break;
            default:
                currentValue = inputValue;
        }
    }

    public static void main(String[] args){
        CalculatorFrame myFrame = new CalculatorFrame();

        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.pack();
        myFrame.setVisible(true);
    }
}
