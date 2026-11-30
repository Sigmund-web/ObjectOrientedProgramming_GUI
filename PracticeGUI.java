
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.util.Random;

public class PracticeGUI {

    public static void main(String[] args) {

        String[] SelectedOperation = { "+" };

        // call the other java file class
        ArithmeticModel Model = new ArithmeticModel();

        JFrame Mainframe = new JFrame("Arithmetic Game");

        JPanel MainPanel = new JPanel(new BorderLayout());

        // HEADER
        JPanel HeaderPanel = new JPanel(new BorderLayout());

        JPanel InnerHeaderPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JLabel HeaderLabel = new JLabel("Arithmetic Game");
        JButton StartButton = new JButton("Start Game");

        InnerHeaderPanel.add(HeaderLabel);
        InnerHeaderPanel.add(StartButton, BorderLayout.SOUTH);

        HeaderPanel.add(InnerHeaderPanel, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel MainContentPanel = new JPanel(new GridBagLayout());

        JPanel NumberContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JTextField Number1 = new JTextField(5);
        JTextField Number2 = new JTextField(5);

        JTextField UserAnswer = new JTextField(5);

        JLabel OperationLabel = new JLabel("+");
        JLabel EqualLabel = new JLabel("=");
        JButton SubmitButton = new JButton("Submit Answer");

        Number1.setEditable(false);
        Number2.setEditable(false);

        // edit size of the box

        Number1.setPreferredSize(new Dimension(120, 70));
        Number2.setPreferredSize(new Dimension(120, 70));

        UserAnswer.setPreferredSize(new Dimension(120, 70));
        SubmitButton.setPreferredSize(new Dimension(120, 40));

        Number1.setFont(new Font("Arial", Font.BOLD, 30));
        Number2.setFont(new Font("Arial", Font.BOLD, 30));

        UserAnswer.setFont(new Font("Arial", Font.BOLD, 30));

        Number1.setHorizontalAlignment(JTextField.CENTER);
        Number2.setHorizontalAlignment(JTextField.CENTER);
        UserAnswer.setHorizontalAlignment(JTextField.CENTER);

        OperationLabel.setFont(new Font("Arial", Font.BOLD, 30));
        EqualLabel.setFont(new Font("Arial", Font.BOLD, 30));

        Number1.setBorder(new LineBorder(Color.BLACK, 2));
        Number2.setBorder(new LineBorder(Color.BLACK, 2));
        UserAnswer.setBorder(new LineBorder(Color.BLACK, 2));

        NumberContainer.add(Number1);
        NumberContainer.add(OperationLabel);
        NumberContainer.add(Number2);
        NumberContainer.add(EqualLabel);
        NumberContainer.add(UserAnswer);
        NumberContainer.add(SubmitButton);

        MainContentPanel.add(NumberContainer);

        // Operations panel
        JPanel OperationPanel = new JPanel(new BorderLayout());

        JPanel InnerOperationPanel = new JPanel(new GridLayout(4, 1, 0, 10));

        JRadioButton Addition = new JRadioButton("Addtion");
        JRadioButton Subtraction = new JRadioButton("Subtraction");
        JRadioButton Multiplication = new JRadioButton("Multiplication");
        JRadioButton Division = new JRadioButton("Division");

        ButtonGroup OperationGroup = new ButtonGroup();

        OperationGroup.add(Addition);
        OperationGroup.add(Subtraction);
        OperationGroup.add(Multiplication);
        OperationGroup.add(Division);

        InnerOperationPanel.add(Addition);
        InnerOperationPanel.add(Subtraction);
        InnerOperationPanel.add(Multiplication);
        InnerOperationPanel.add(Division);

        OperationPanel.add(InnerOperationPanel, BorderLayout.SOUTH);

        Addition.addActionListener(e -> {
            OperationLabel.setText("+");
            SelectedOperation[0] = "+";
            Model.GenerateNumber();

            Number1.setText(String.valueOf(Model.number1));
            Number2.setText(String.valueOf(Model.number2));

        });

        Subtraction.addActionListener(e -> {
            OperationLabel.setText("-");
            SelectedOperation[0] = "-";
            Model.GenerateNumber();

            Number1.setText(String.valueOf(Model.number1));
            Number2.setText(String.valueOf(Model.number2));

        });

        Multiplication.addActionListener(e -> {
            OperationLabel.setText("×");
            SelectedOperation[0] = "×";
            Model.GenerateNumber();

            Number1.setText(String.valueOf(Model.number1));
            Number2.setText(String.valueOf(Model.number2));

        });

        Division.addActionListener(e -> {
            OperationLabel.setText("÷");
            SelectedOperation[0] = "÷";
            Model.GenerateNumber();

            Number1.setText(String.valueOf(Model.number1));
            Number2.setText(String.valueOf(Model.number2));

        });
        // RESULT
        JPanel ResultPanel = new JPanel();

        JLabel ResultLabel = new JLabel("Your result will appear here.");

        ResultPanel.add(ResultLabel);

        // Action Listener to Start Button

        StartButton.addActionListener(e -> {

            Model.GenerateNumber();

            Number1.setText(String.valueOf(Model.number1));
            Number2.setText(String.valueOf(Model.number2));

            int Answer = ArithmeticModel.CalculateAnswer(
                    Model.number1,
                    Model.number2,
                    SelectedOperation[0]);

            System.out.println("Correct Answer: " + Answer);

        });

        // ADD PANELS
        MainPanel.add(HeaderPanel, BorderLayout.NORTH);
        MainPanel.add(MainContentPanel, BorderLayout.CENTER);
        MainPanel.add(ResultPanel, BorderLayout.SOUTH);
        MainPanel.add(OperationPanel, BorderLayout.WEST);

        Mainframe.add(MainPanel);

        Mainframe.setSize(1000, 700);
        Mainframe.setMinimumSize(new Dimension(700, 500));
        Mainframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Mainframe.setLocationRelativeTo(null);
        Mainframe.setVisible(true);
    }

}
