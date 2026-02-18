import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RockPaperScissorsFrame extends JFrame
{
    JPanel mainPnl, cmdPnl, statsPnl, resultsPnl;
    JButton rockBtn, paperBtn, scissorsBtn, quitBtn;
    ImageIcon rockIcon, paperIcon, scissorsIcon, quitIcon;
    JLabel playerWins, cpuWins, ties;
    JTextField playerWinsTF,cpuWinsTF, tiesTF;
    JTextArea resultsTA;
    JScrollPane scroller;

    public RockPaperScissorsFrame()
    {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);
        createStatsPanel();
        createResultsPanel();
        createCommandPanel();

        setTitle("Rock Paper Scissors Game");
        setSize(750, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void createStatsPanel()
    {
        int playerCount = 0;
        int cpuCount = 0;
        int tiesCount = 0;

        statsPnl = new JPanel();
        playerWins = new JLabel("Player Wins: ");
        playerWins.setFont(new Font("Sans-serif", Font.BOLD, 20));
        cpuWins = new JLabel("Computer Wins: ");
        cpuWins.setFont(new Font("Sans-serif", Font.BOLD, 20));
        ties = new JLabel("Ties: ");
        ties.setFont(new Font("Sans-serif", Font.BOLD, 20));
        playerWinsTF = new JTextField();
        playerWinsTF.setFont(new Font("Sans-serif", Font.PLAIN, 20));
        playerWinsTF.setText("" + playerCount);
        playerWinsTF.setEditable(false);
        cpuWinsTF = new JTextField();
        cpuWinsTF.setFont(new Font("Sans-serif", Font.PLAIN, 20));
        cpuWinsTF.setText("" + cpuCount);
        cpuWinsTF.setEditable(false);
        tiesTF = new JTextField();
        tiesTF.setFont(new Font("Sans-serif", Font.PLAIN, 20));
        tiesTF.setText("" + tiesCount);
        tiesTF.setEditable(false);

        statsPnl.add(playerWins);
        statsPnl.add(playerWinsTF);
        statsPnl.add(cpuWins);
        statsPnl.add(cpuWinsTF);
        statsPnl.add(ties);
        statsPnl.add(tiesTF);
        mainPnl.add(statsPnl, BorderLayout.NORTH);
    }

    public void createResultsPanel()
    {
        resultsPnl = new JPanel();
        resultsTA = new JTextArea(20, 50);
        resultsTA.setFont(new Font("Sans-serif", Font.PLAIN, 16));
        resultsTA.setEditable(false);
        scroller = new JScrollPane(resultsTA);

        resultsPnl.add(scroller);
        mainPnl.add(resultsPnl, BorderLayout.CENTER);
    }

    public void createCommandPanel()
    {
        cmdPnl = new JPanel(new GridLayout(1, 4));
        rockIcon = new ImageIcon("src/rockIcon.jpg");
        rockBtn = new JButton("Rock");
        rockBtn.setVerticalTextPosition(JButton.BOTTOM);
        rockBtn.setHorizontalTextPosition(JButton.CENTER);
        rockBtn.setIcon(rockIcon);
        rockBtn.addActionListener((ActionEvent e) -> {

        });
        cmdPnl.add(rockBtn);
        paperIcon = new ImageIcon("src/paperIcon.jpg");
        paperBtn = new JButton("Paper");
        paperBtn.setVerticalTextPosition(JButton.BOTTOM);
        paperBtn.setHorizontalTextPosition(JButton.CENTER);
        paperBtn.setIcon(paperIcon);
        paperBtn.addActionListener((ActionEvent e) -> {

        });
        cmdPnl.add(paperBtn);
        scissorsIcon = new ImageIcon("src/scissorsIcon.jpg");
        scissorsBtn = new JButton("Scissors");
        scissorsBtn.setVerticalTextPosition(JButton.BOTTOM);
        scissorsBtn.setHorizontalTextPosition(JButton.CENTER);
        scissorsBtn.setIcon(scissorsIcon);
        scissorsBtn.addActionListener((ActionEvent e) -> {

        });
        cmdPnl.add(scissorsBtn);
        quitIcon = new ImageIcon("src/quitIcon.png");
        quitBtn = new JButton("Quit");
        quitBtn.setVerticalTextPosition(JButton.BOTTOM);
        quitBtn.setHorizontalTextPosition(JButton.CENTER);
        quitBtn.setIcon(quitIcon);
        quitBtn.addActionListener((ActionEvent e) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
        });
        cmdPnl.add(quitBtn);
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        cmdPnl.setBorder(border);
        mainPnl.add(cmdPnl, BorderLayout.SOUTH);
    }

    public static void main(String[] args)
    {
        /*class LeastUsed implements Strategy
        {
            @Override
            public String getMove(String playerMove)
            {
                String computerMove = "";
            }
        }

        class MostUsed implements Strategy
        {
            @Override
            public String getMove(String playerMove)
            {

            }
        }

        class LastUsed implements Strategy
        {
            @Override
            public String getMove(String playerMove)
            {

            }
        }*/

        SwingUtilities.invokeLater(() -> new RockPaperScissorsFrame());
    }
}
