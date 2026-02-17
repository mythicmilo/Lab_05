import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RockPaperScissorsFrame extends JFrame
{
    JPanel mainPnl, cmdPnl, statsPnl, displayPnl;
    JButton rockBtn, paperBtn, scissorsBtn, quitBtn;
    ImageIcon rockIcon, paperIcon, scissorsIcon, quitIcon;
    JLabel playerWins, cpuWins, ties;
    JTextField playerWs,cpuWs, tie;
    JTextArea resultsTA;
    JScrollPane scroller;

    public RockPaperScissorsFrame()
    {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);
        createCommandPanel();

        setTitle("Rock Paper Scissors Game");
        setSize(750, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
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
        cmdPnl.add(paperBtn);
        scissorsIcon = new ImageIcon("src/scissorsIcon.jpg");
        scissorsBtn = new JButton("Scissors");
        scissorsBtn.setVerticalTextPosition(JButton.BOTTOM);
        scissorsBtn.setHorizontalTextPosition(JButton.CENTER);
        scissorsBtn.setIcon(scissorsIcon);
        cmdPnl.add(scissorsBtn);
        quitIcon = new ImageIcon("src/quitIcon.png");
        quitBtn = new JButton("Quit");
        quitBtn.setVerticalTextPosition(JButton.BOTTOM);
        quitBtn.setHorizontalTextPosition(JButton.CENTER);
        quitBtn.setIcon(quitIcon);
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
