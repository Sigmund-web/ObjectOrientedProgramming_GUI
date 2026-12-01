
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class PracticeGUI {

    public static void main(String[] args) {

        // =========================
        // VARIABLES AND MODEL
        // =========================

        String[] SelectedOperation = { "+" };
        boolean[] GameStarted = { false };

        ArithmeticModel Model = new ArithmeticModel();

        // =========================
        // MAIN FRAME
        // =========================

        JFrame Mainframe = new JFrame("Arithmetic Game");

        JPanel MainPanel = new JPanel(new BorderLayout());

        // =========================
        // HEADER PANEL
        // =========================

        JPanel HeaderPanel = new JPanel(new BorderLayout());

        JPanel InnerHeaderPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10));

        JLabel HeaderLabel = new JLabel("Arithmetic Game");

        HeaderLabel.setFont(new Font("Arial", Font.BOLD, 70));

        JButton StartButton = new JButton("Start Game");

        InnerHeaderPanel.add(HeaderLabel);
        InnerHeaderPanel.add(StartButton);

        HeaderPanel.add(InnerHeaderPanel, BorderLayout.NORTH);

        // =========================
        // MAIN CONTENT PANEL
        // =========================

        JPanel MainContentPanel = new JPanel(new GridBagLayout());

        JPanel NumberContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JTextField Number1 = new JTextField(5);
        JTextField Number2 = new JTextField(5);
        JTextField UserAnswer = new JTextField(5);

        JLabel OperationLabel = new JLabel("+");
        JLabel EqualLabel = new JLabel("=");

        JButton SubmitButton = new JButton("Submit Answer");

        // Make random number fields non-editable
        Number1.setEditable(false);
        Number2.setEditable(false);

        // Set component sizes
        Number1.setPreferredSize(new Dimension(120, 70));
        Number2.setPreferredSize(new Dimension(120, 70));
        UserAnswer.setPreferredSize(new Dimension(120, 70));

        SubmitButton.setPreferredSize(new Dimension(150, 40));

        // Set fonts
        Number1.setFont(new Font("Arial", Font.BOLD, 30));
        Number2.setFont(new Font("Arial", Font.BOLD, 30));
        UserAnswer.setFont(new Font("Arial", Font.BOLD, 30));

        OperationLabel.setFont(new Font("Arial", Font.BOLD, 30));
        EqualLabel.setFont(new Font("Arial", Font.BOLD, 30));

        // Center text inside fields
        Number1.setHorizontalAlignment(JTextField.CENTER);
        Number2.setHorizontalAlignment(JTextField.CENTER);
        UserAnswer.setHorizontalAlignment(JTextField.CENTER);

        // Set borders
        Number1.setBorder(new LineBorder(Color.BLACK, 2));
        Number2.setBorder(new LineBorder(Color.BLACK, 2));
        UserAnswer.setBorder(new LineBorder(Color.BLACK, 2));

        // Add components to number container
        NumberContainer.add(Number1);
        NumberContainer.add(OperationLabel);
        NumberContainer.add(Number2);
        NumberContainer.add(EqualLabel);
        NumberContainer.add(UserAnswer);
        NumberContainer.add(SubmitButton);

        MainContentPanel.add(NumberContainer);

        // =========================
        // OPERATIONS PANEL
        // =========================

        JPanel OperationPanel = new JPanel(new BorderLayout());

        JPanel InnerOperationPanel = new JPanel(
                new GridLayout(4, 1, 0, 10));

        JRadioButton Addition = new JRadioButton("Addition");
        JRadioButton Subtraction = new JRadioButton("Subtraction");
        JRadioButton Multiplication = new JRadioButton("Multiplication");
        JRadioButton Division = new JRadioButton("Division");

        // Allow only one operation at a time
        ButtonGroup OperationGroup = new ButtonGroup();

        OperationGroup.add(Addition);
        OperationGroup.add(Subtraction);
        OperationGroup.add(Multiplication);
        OperationGroup.add(Division);

        Addition.setSelected(true);

        // Add radio buttons to panel
        InnerOperationPanel.add(Addition);
        InnerOperationPanel.add(Subtraction);
        InnerOperationPanel.add(Multiplication);
        InnerOperationPanel.add(Division);

        OperationPanel.add(InnerOperationPanel, BorderLayout.NORTH);

        // =========================
        // RADIO BUTTON LISTENERS
        // =========================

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

        // =========================
        // RESULT PANEL
        // =========================

        JPanel ResultPanel = new JPanel();

        JLabel ResultLabel = new JLabel("Your result will appear here.");

        ResultPanel.add(ResultLabel);

        // =========================
        // SCORE PANELS
        // =========================

        JPanel CorrectAnswerPanel = new JPanel();
        JPanel WrongAnswerPanel = new JPanel();

        JLabel CorrectAnswerLabel = new JLabel("Correct Answer: 0");
        JLabel WrongAnswerLabel = new JLabel("Wrong Answer: 0");

        CorrectAnswerLabel.setPreferredSize(new Dimension(180, 70));
        CorrectAnswerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        CorrectAnswerLabel.setBorder(new LineBorder(Color.BLACK, 2));
        CorrectAnswerLabel.setHorizontalAlignment(JLabel.CENTER);

        WrongAnswerLabel.setPreferredSize(new Dimension(180, 70));
        WrongAnswerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        WrongAnswerLabel.setBorder(new LineBorder(Color.BLACK, 2));
        WrongAnswerLabel.setHorizontalAlignment(JLabel.CENTER);

        CorrectAnswerPanel.add(CorrectAnswerLabel);
        WrongAnswerPanel.add(WrongAnswerLabel);

        // =========================
        // SCORE CONTAINER
        // =========================

        JPanel ScorePanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 20, 10));

        ScorePanel.add(CorrectAnswerPanel);
        ScorePanel.add(WrongAnswerPanel);

        // =========================
        // OUTER BOTTOM PANEL
        // =========================

        JPanel OuterScorePanel = new JPanel(new BorderLayout());

        OuterScorePanel.add(ResultPanel, BorderLayout.CENTER);
        OuterScorePanel.add(ScorePanel, BorderLayout.EAST);

        // =========================
        // START BUTTON LISTENER
        // =========================

        StartButton.addActionListener(e -> {

            Model.GenerateNumber();
            Number1.setText(String.valueOf(Model.number1));
            Number2.setText(String.valueOf(Model.number2));

            UserAnswer.setText("");

            ResultLabel.setText("Solve the problem!");

            GameStarted[0] = true;

        });

        // =========================
        // SUBMIT BUTTON LISTENER
        // =========================

        SubmitButton.addActionListener(e -> {

            // Check if the game has started
            if (!GameStarted[0]) {

                ResultLabel.setText("Please start the game first!");

                return;
            }

            try {

                // Get user's answer
                int UserInput = Integer.parseInt(UserAnswer.getText());

                // Calculate correct answer
                int CorrectAnswer = ArithmeticModel.CalculateAnswer(
                        Model.number1,
                        Model.number2,
                        SelectedOperation[0]);

                // Compare answers
                if (UserInput == CorrectAnswer) {

                    ResultLabel.setText("Correct Answer!");

                } else {

                    ResultLabel.setText("Wrong Answer! Try Again.");

                }

            } catch (NumberFormatException ex) {

                ResultLabel.setText("Please enter a valid number!");

            }

        });

        // =========================
        // ADD PANELS TO MAIN PANEL
        // =========================

        MainPanel.add(HeaderPanel, BorderLayout.NORTH);
        MainPanel.add(MainContentPanel, BorderLayout.CENTER);
        MainPanel.add(OperationPanel, BorderLayout.WEST);
        MainPanel.add(OuterScorePanel, BorderLayout.SOUTH);

        // =========================
        // FRAME SETTINGS
        // =========================

        Mainframe.add(MainPanel);

        Mainframe.setSize(1000, 700);
        Mainframe.setMinimumSize(new Dimension(700, 700));
        Mainframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Mainframe.setLocationRelativeTo(null);
        Mainframe.setVisible(true);

    }
}
