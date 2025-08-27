package advancedquizgame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QuizGame extends JFrame {
    private Quiz quiz;
    private Player player;
    private int currentQuestionIndex;
    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionsGroup;
    private JButton nextButton;
    private JLabel scoreLabel;
    private JPanel mainPanel;

    public QuizGame() {
        quiz = new Quiz();
        initializeQuestions();

        setTitle("Advanced Quiz Game");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // Center the window

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        questionLabel = new JLabel("Question");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(4, 1));
        optionButtons = new JRadioButton[4];
        optionsGroup = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionsGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        mainPanel.add(optionsPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.addActionListener(new NextButtonListener());
        bottomPanel.add(nextButton, BorderLayout.EAST);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        bottomPanel.add(scoreLabel, BorderLayout.WEST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        player = new Player(JOptionPane.showInputDialog(this, "Enter your good name:"));
        setCurrentQuestion(0);

        add(mainPanel);
        setVisible(true);
    }

    private void initializeQuestions() {
        quiz.addQuestion(new Question("Which keyword is used to inherit a class in Java?", new String[]{"extends", "implements", "inherits", "instanceof"}, 0));
        quiz.addQuestion(new Question("Which of the following is used to handle exceptions in Java?", new String[]{"do-while", "try-catch", "if-else", "for-each"}, 1));
        quiz.addQuestion(new Question("Which of the following is not a primitive data type in Java?", new String[]{"int", "boolean", "String ", "char"}, 2));
    }

    private void setCurrentQuestion(int index) {
        if (index < quiz.getNumberOfQuestions()) {
            currentQuestionIndex = index;
            Question question = quiz.getQuestion(index);
            questionLabel.setText("Question " + (index + 1) + ": " + question.getQuestionText());
            String[] options = question.getOptions();
            for (int i = 0; i < options.length; i++) {
                optionButtons[i].setText(options[i]);
                optionButtons[i].setSelected(false);
            }
        } else {
            endQuiz();
        }
    }

    private void endQuiz() {
        JOptionPane.showMessageDialog(this, player.getName() + ", your final score is: " + quiz.getScore() + "/" + quiz.getNumberOfQuestions());
        System.exit(0);
    }

    private class NextButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            for (int i = 0; i < optionButtons.length; i++) {
                if (optionButtons[i].isSelected()) {
                    if (quiz.getQuestion(currentQuestionIndex).isCorrect(i)) {
                        quiz.increaseScore();
                    }
                    scoreLabel.setText("Score: " + quiz.getScore());
                    setCurrentQuestion(currentQuestionIndex + 1);
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizGame());
    }
}