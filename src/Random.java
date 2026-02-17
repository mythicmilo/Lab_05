public class Random implements Strategy
{
    @Override
    public String getMove(String playerMove)
    {
        String computerMove = "";
        String[] move = {"R", "P", "S"};
        int min = 0;
        int max = 2;
        int range = max - min + 1;
        int moveIndex = (int)(Math.random() * 3) + min;
        computerMove = move[moveIndex];
        return computerMove;
    }
}
