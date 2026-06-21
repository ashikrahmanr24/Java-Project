import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class RockPaperScissorGame extends JFrame implements ActionListener {

    private JButton rockBtn, paperBtn, scissorBtn;
    private JLabel userScoreLabel, compScoreLabel, resultLabel;

    private int userScore = 0;
    private int compScore = 0;

    String[] choices = {"Rock", "Paper", "Scissor"};
    Random random = new Random();

    public RockPaperScissorGame() {

        setTitle("Rock Paper Scissor Game");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.PINK);

        JLabel title = new JLabel("Rock Paper Scissor");
        title.setBounds(120, 20, 300, 40);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);

        userScoreLabel = new JLabel("Your Score: 0");
        userScoreLabel.setBounds(40, 80, 180, 30);
        userScoreLabel.setFont(new Font("Arial", Font.BOLD, 18));

        compScoreLabel = new JLabel("Computer Score: 0");
        compScoreLabel.setBounds(250, 80, 200, 30);
        compScoreLabel.setFont(new Font("Arial", Font.BOLD, 18));

        add(userScoreLabel);
        add(compScoreLabel);

        resultLabel = new JLabel("Make Your Move!");
        resultLabel.setBounds(130, 130, 300, 30);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(resultLabel);

        rockBtn = new JButton("ROCK");
        rockBtn.setBounds(40, 220, 120, 50);
        rockBtn.addActionListener(this);
        add(rockBtn);

        paperBtn = new JButton("PAPER");
        paperBtn.setBounds(180, 220, 120, 50);
        paperBtn.addActionListener(this);
        add(paperBtn);

        scissorBtn = new JButton("SCISSOR");
        scissorBtn.setBounds(320, 220, 120, 50);
        scissorBtn.addActionListener(this);
        add(scissorBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userMove = "";

        if (e.getSource() == rockBtn)
            userMove = "Rock";
        else if (e.getSource() == paperBtn)
            userMove = "Paper";
        else if (e.getSource() == scissorBtn)
            userMove = "Scissor";

        String compMove = choices[random.nextInt(3)];

        String winner = checkWinner(userMove, compMove);

        if (winner.equals("User")) {
            userScore++;
            resultLabel.setText("You Win! (" + userMove + " vs " + compMove + ")");
        } else if (winner.equals("Computer")) {
            compScore++;
            resultLabel.setText("You Lose! (" + userMove + " vs " + compMove + ")");
        } else {
            resultLabel.setText("It's a Draw! (" + userMove + " vs " + compMove + ")");
        }

        userScoreLabel.setText("Your Score: " + userScore);
        compScoreLabel.setText("Computer Score: " + compScore);

        if (userScore == 5) {
            JOptionPane.showMessageDialog(this, "YOU WON THE GAME!");
            resetGame();
        } else if (compScore == 5) {
            JOptionPane.showMessageDialog(this, "COMPUTER WON THE GAME!");
            resetGame();
        }
    }

    private String checkWinner(String user, String comp) {

        if (user.equals(comp))
            return "Draw";

        if (user.equals("Rock") && comp.equals("Scissor"))
            return "User";

        if (user.equals("Paper") && comp.equals("Rock"))
            return "User";

        if (user.equals("Scissor") && comp.equals("Paper"))
            return "User";

        return "Computer";
    }

    private void resetGame() {

        userScore = 0;
        compScore = 0;

        userScoreLabel.setText("Your Score: 0");
        compScoreLabel.setText("Computer Score: 0");
        resultLabel.setText("New Game Started!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RockPaperScissorGame());
    }
}