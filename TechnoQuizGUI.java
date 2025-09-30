import java.awt.*;
import javax.swing.*;

public class TechnoQuizGUI {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JPanel titleScreen, difficultyScreen, quizScreen, resultScreen;
    private JTextField answerField;
    private JButton submitButton, restartButton, exitButton, backButton;
    private JLabel questionLabel, resultLabel, scoreLabel;

    // questionnaires

    private String[][] easyQuestions = {
            { "What does IT mean?", "Information Technology" },
            { "What do we use to type?", "keyboard" },
            { "What is the name of the machine we use to print?", "Printer" },
            { "What do we press to delete a word?", "backspace" },
            { "What do we call a small computer we can carry?", "Laptop" }
    };

    private String[][] mediumQuestions = {
            { "What does HTML stand for?", " HyperText Markup Language" },
            { "What does Wi-Fi stand for?", "Wireless Fidelity" },
            { "What is the meaning of HTTPS?", "HyperText Transfer Protocol Secure" },
            { "What does USB stand for??", "Universal Serial Bus" },
            { "What is the extension of a Java source file?", ".java" }
    };

    private String[][] hardQuestions = {
            { "Which class is used to create dynamic arrays in Java?", "ArrayList" },
            { "Which method is called automatically when an object is created?", "Constructor" },
            { "What is the size of a long data type in Java?", "8 bytes" },
            { "Which device connects different networks together?", "Router" },
            { "Which type of malware encrypts a user’s files and demands payment?", "Ransomware" }
    };

    private String[][] currentQuestions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    public TechnoQuizGUI() {
        frame = new JFrame("Techno Quiz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // for individual screens
        createTitleScreen();
        createDifficultyScreen();
        createQuizScreen();
        createResultScreen();

        // para mapunta kapag tinawag action listener
        mainPanel.add(titleScreen, "Title");
        mainPanel.add(difficultyScreen, "Difficulty");
        mainPanel.add(quizScreen, "Quiz");
        mainPanel.add(resultScreen, "Result");

        // paraa maging visible
        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void createTitleScreen() {
        titleScreen = new JPanel(new BorderLayout());
        titleScreen.setBackground(new Color(173, 216, 230)); // Pastel Blue (Light Blue)

        JLabel titleLabel = new JLabel("Techno Quiz", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 70)); // size ng font

        JPanel buttonPanel = new JPanel();
        JButton startButton = new JButton("Start");
        JButton exitButton = new JButton("Quit");

        startButton.setFont(new Font("Arial", Font.PLAIN, 20)); // size ng font
        exitButton.setFont(new Font("Arial", Font.PLAIN, 20)); // size ng font

        startButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty")); // para mapunta sa difficulty
        exitButton.addActionListener(e -> System.exit(0)); // exit

        buttonPanel.add(startButton); // para magshow sa screen
        buttonPanel.add(exitButton); // para magshow sa screen

        titleScreen.add(titleLabel, BorderLayout.CENTER);
        titleScreen.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void createDifficultyScreen() {
        difficultyScreen = new JPanel(new GridLayout(6, 3)); // size at location ng buttons
        difficultyScreen.setBackground(new Color(173, 216, 230)); // Pastel Blue (Light Blue)
        JLabel difficultyLabel = new JLabel("Select Difficulty: ", SwingConstants.CENTER);
        difficultyLabel.setFont(new Font("Arial", Font.BOLD, 30)); // select difficulty size

        JButton easyButton = new JButton("Easy"); // button
        JButton mediumButton = new JButton("Normal"); // button
        JButton hardButton = new JButton("Hard"); // button

        easyButton.setFont(new Font("Arial", Font.PLAIN, 20)); // size ng font
        mediumButton.setFont(new Font("Arial", Font.PLAIN, 20)); // size ng font
        hardButton.setFont(new Font("Arial", Font.PLAIN, 20)); // size ng font

        // para mapunta sa selected questions
        easyButton.addActionListener(e -> startQuiz(easyQuestions));
        mediumButton.addActionListener(e -> startQuiz(mediumQuestions));
        hardButton.addActionListener(e -> startQuiz(hardQuestions));

        // para lumabas sa screen
        difficultyScreen.add(difficultyLabel);
        difficultyScreen.add(easyButton);
        difficultyScreen.add(mediumButton);
        difficultyScreen.add(hardButton);
    }

    private void createQuizScreen() {
        quizScreen = new JPanel(new GridLayout(6, 1)); // size and loc ng buttons
        quizScreen.setBackground(new Color(173, 216, 230)); // Pastel Blue (Light Blue)
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20)); // size ng questions
        answerField = new JTextField();

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.PLAIN, 20));
        submitButton.addActionListener(e -> checkAnswer());

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 20));
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty"));

        // para lumabas sa screen
        quizScreen.add(questionLabel);
        quizScreen.add(answerField);
        quizScreen.add(submitButton);
        quizScreen.add(backButton);

    }

    private void createResultScreen() {
        resultScreen = new JPanel(new GridLayout(4, 1));
        resultScreen.setBackground(new Color(173, 216, 230)); // Pastel Blue (Light Blue)
        resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel buttonPanel = new JPanel();
        restartButton = new JButton("Play Again");
        exitButton = new JButton("Quit");

        restartButton.setFont(new Font("Arial", Font.PLAIN, 20));
        exitButton.setFont(new Font("Arial", Font.PLAIN, 20));

        restartButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty")); // para mapunta sa difficulty
        exitButton.addActionListener(e -> cardLayout.show(mainPanel, "Title")); // para mapunta sa title

        // para magshow sa screen
        buttonPanel.add(restartButton);
        buttonPanel.add(exitButton);

        resultScreen.add(resultLabel);
        resultScreen.add(scoreLabel);
        resultScreen.add(new JLabel("Would you like to play again?", SwingConstants.CENTER));
        resultScreen.setFont(new Font("Arial", Font.PLAIN, 30));

        resultScreen.add(buttonPanel);
    }

    private void startQuiz(String[][] questions) {
        currentQuestions = questions;
        currentQuestionIndex = 0;
        score = 0;
        loadQuestion();
        cardLayout.show(mainPanel, "Quiz");
    }

    private void loadQuestion() {
        if (currentQuestionIndex < currentQuestions.length) {
            String[] questionData = currentQuestions[currentQuestionIndex];
            questionLabel.setText(questionData[0]);
            answerField.setText("");
        } else {
            resultLabel.setText("Quiz Over!");
            scoreLabel.setText("Final Score: " + score);
            cardLayout.show(mainPanel, "Result");
        }
    }

    private void checkAnswer() {
        String correctAnswer = currentQuestions[currentQuestionIndex][1];
        if (answerField.getText().trim().equalsIgnoreCase(correctAnswer)) {
            JOptionPane.showMessageDialog(frame, "Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
            score++;
        } else {
            JOptionPane.showMessageDialog(frame, "Wrong! The correct answer is: " + correctAnswer, "Result",
                    JOptionPane.WARNING_MESSAGE);
        }

        scoreLabel.setText("Score: " + score);
        currentQuestionIndex++;
        loadQuestion();
    }

    public static void main(String[] args) {
        new TechnoQuizGUI();
    }
}
