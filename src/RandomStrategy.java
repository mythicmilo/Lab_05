import java.util.Random;

public class RandomStrategy implements Strategy
{
    @Override
    public String getMove(String playerMove)
    {
        String computerMove = "";
        String[] move = {"R", "P", "S"};
        Random rnd = new Random();
        int moveIndex = rnd.nextInt(3);
        computerMove = move[moveIndex];
        return computerMove;
    }
}
