import javax.swing.*;

public class RockPaperScissorsFrame extends JFrame
{
    JPanel mainPnl, cmdPnl, statsPnl, displayPnl;
    JButton rockBtn, paperBtn, scissorsBtn, quitBtn;
    ImageIcon rockIcon, paperIcon, scissorsIcon, quitIcon;
    JLabel playerWins, cpuWins, ties;
    JTextField playerWs,cpuWs, tie;
    JTextArea resultsTA;
    JScrollPane scroller;

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new RockPaperScissorsFrame());
    }
}
