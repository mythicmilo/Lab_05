import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RockPaperScissorsFrame extends JFrame
{
    JPanel mainPnl, cmdPnl, statsPnl, resultsPnl;
    JButton rockBtn, paperBtn, scissorsBtn, quitBtn;
    ImageIcon rockIcon, paperIcon, scissorsIcon, quitIcon;
    JLabel playerWins, cpuWins, ties;
    JTextField playerWinsTF,cpuWinsTF, tiesTF;
    JTextArea resultsTA;
    JScrollPane scroller;

    int playerCount = 0;
    int cpuCount = 0;
    int tiesCount = 0;

    int playerRock = 0;
    int playerPaper = 0;
    int playerScissors = 0;

    String cpuMove = "";
    String lastMove = "";
    String cpuStrategy = "";

    Cheat cheat = new Cheat();
    RandomStrategy random = new RandomStrategy();

    //Creates the frame for the game
    public RockPaperScissorsFrame()
    {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);
        createStatsPanel();
        createResultsPanel();
        createCommandPanel();

        setTitle("Rock Paper Scissors Game");
        setSize(800, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    //Creates panel that displays win and tie counts
    public void createStatsPanel()
    {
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

    //Creates panel to display results of rounds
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

    //Creates command panel w/ rock, paper, scissors and quit btns
    public void createCommandPanel()
    {
        cmdPnl = new JPanel(new GridLayout(1, 4));
        rockIcon = new ImageIcon("src/rockIcon.jpg");
        rockBtn = new JButton("Rock");
        rockBtn.setVerticalTextPosition(JButton.BOTTOM);
        rockBtn.setHorizontalTextPosition(JButton.CENTER);
        rockBtn.setIcon(rockIcon);
        rockBtn.addActionListener((ActionEvent e) -> {
            playerRock++;
            resolveMove("R");
            lastMove = "R";
        });
        cmdPnl.add(rockBtn);
        paperIcon = new ImageIcon("src/paperIcon.jpg");
        paperBtn = new JButton("Paper");
        paperBtn.setVerticalTextPosition(JButton.BOTTOM);
        paperBtn.setHorizontalTextPosition(JButton.CENTER);
        paperBtn.setIcon(paperIcon);
        paperBtn.addActionListener((ActionEvent e) -> {
            playerPaper++;
            resolveMove("P");
            lastMove = "P";
        });
        cmdPnl.add(paperBtn);
        scissorsIcon = new ImageIcon("src/scissorsIcon.jpg");
        scissorsBtn = new JButton("Scissors");
        scissorsBtn.setVerticalTextPosition(JButton.BOTTOM);
        scissorsBtn.setHorizontalTextPosition(JButton.CENTER);
        scissorsBtn.setIcon(scissorsIcon);
        scissorsBtn.addActionListener((ActionEvent e) -> {
            playerScissors++;
            resolveMove("S");
            lastMove = "S";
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
        Border border = BorderFactory.createLineBorder(Color.BLACK, 3);
        cmdPnl.setBorder(border);
        mainPnl.add(cmdPnl, BorderLayout.SOUTH);
    }

    //Checks player and cpu moves and determines result
    //Increments appropriate win/tie count
    public void resultCheck(String playerMove, String cpuMove)
    {
        if (playerMove.equals("R") && cpuMove.equals("S"))
        {
            resultsTA.append("Rock breaks scissors. (Player Wins! CPU Strategy: " + cpuStrategy + ")" + "\n");
            playerCount++;
            playerWinsTF.setText("" + playerCount);
        }
        else if (playerMove.equals("P") && cpuMove.equals("R"))
        {
            resultsTA.append("Paper covers rock. (Player Wins! CPU Strategy: " + cpuStrategy + ")" + "\n");
            playerCount++;
            playerWinsTF.setText("" + playerCount);
        }
        else if (playerMove.equals("S") && cpuMove.equals("P"))
        {
            resultsTA.append("Scissors cuts paper. (Player Wins! CPU Strategy: " + cpuStrategy + ")" + "\n");
            playerCount++;
            playerWinsTF.setText("" + playerCount);
        }
        else if (cpuMove.equals("R") && playerMove.equals("S"))
        {
            resultsTA.append("Rock breaks scissors. (Computer Wins! CPU Strategy: " + cpuStrategy + ")" + "\n");
            cpuCount++;
            cpuWinsTF.setText("" + cpuCount);
        }
        else if (cpuMove.equals("P") && playerMove.equals("R"))
        {
            resultsTA.append("Paper covers rock. (Computer Wins! CPU Strategy: " + cpuStrategy + ")" + "\n");
            cpuCount++;
            cpuWinsTF.setText("" + cpuCount);
        }
        else if (cpuMove.equals("S") && playerMove.equals("P"))
        {
            resultsTA.append("Scissors cuts paper. (Computer Wins! CPU Strategy: " + cpuStrategy + ")" + "\n");
            cpuCount++;
            cpuWinsTF.setText("" + cpuCount);
        }
        else if (cpuMove.equals("R") && playerMove.equals("R"))
        {
            resultsTA.append("It's rock against rock. (It's a tie! CPU Strategy: " + cpuStrategy + ")" + "\n");
            tiesCount++;
            tiesTF.setText("" + tiesCount);
        }
        else if (cpuMove.equals("P") && playerMove.equals("P"))
        {
            resultsTA.append("It's paper against paper. (It's a tie! CPU Strategy: " + cpuStrategy + ")" + "\n");
            tiesCount++;
            tiesTF.setText("" + tiesCount);
        }
        else if (cpuMove.equals("S") && playerMove.equals("S"))
        {
            resultsTA.append("It's scissors against scissors. (It's a tie! CPU Strategy: " + cpuStrategy + ")" + "\n");
            tiesCount++;
            tiesTF.setText("" + tiesCount);
        }
    }

    //Determines which strategy to use for cpu move
    //Passes player and cpu moves to resultCheck()
    public void resolveMove(String playerMove)
    {
        Random rnd = new Random();
        int strategyChoice = rnd.nextInt(100) + 1;
        if (strategyChoice < 11)
        {
            cpuMove = cheat.getMove(playerMove);
            cpuStrategy = "Cheat";
            resultCheck(playerMove, cpuMove);
        }
        else if (strategyChoice < 31)
        {
            cpuMove = leastUsed.getMove(playerMove);
            resultCheck(playerMove, cpuMove);
        }
        else if (strategyChoice < 51)
        {
            cpuMove = mostUsed.getMove(playerMove);
            resultCheck(playerMove, cpuMove);
        }
        else if (strategyChoice < 71)
        {
            cpuMove = lastUsed.getMove(playerMove);
            resultCheck(playerMove, cpuMove);
        }
        else
        {
            cpuMove = random.getMove(playerMove);
            cpuStrategy = "Random";
            resultCheck(playerMove, cpuMove);
        }
    }

    //Inner class that uses Strategy interface
    //Determines the least used move by player and returns cpu move that counters it
    class LeastUsed implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            cpuStrategy = "Least Used";
            int min = Math.min(playerRock, Math.min(playerPaper, playerScissors));
            //if counts are the same, get random cpu move
            if (playerRock == playerPaper && playerPaper == playerScissors)
            {
                return random.getMove(playerMove);
            }
            else if (playerRock == min)
            {
                return "P";
            }
            else if (playerPaper == min)
            {
                return "S";
            }
            else
            {
                return "R";
            }
        }
    }

    //Inner class that uses Strategy interface
    //Determines the most used move by player and returns cpu move that counters it
    class MostUsed implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            cpuStrategy = "Most Used";
            int max = Math.max(playerRock, Math.max(playerPaper, playerScissors));
            //if counts are the same, get random cpu move
            if (playerRock == playerPaper && playerPaper == playerScissors)
            {
                return random.getMove(playerMove);
            }
            else if (playerRock == max)
            {
                return "P";
            }
            else if (playerPaper == max)
            {
                return "S";
            }
            else
            {
                return "R";
            }
        }
    }

    //Inner class that uses Strategy interface
    //Determines the last used move by player and returns cpu move that counters it
    class LastUsed implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            cpuStrategy = "Last Used";
            //if no last move, get random cpu move
            if (lastMove.equals(""))
            {
                return random.getMove(playerMove);
            }
            else
            {
                return lastMove;
            }
        }
    }

    LeastUsed leastUsed = new LeastUsed();
    MostUsed mostUsed = new MostUsed();
    LastUsed lastUsed = new LastUsed();

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new RockPaperScissorsFrame());
    }
}
