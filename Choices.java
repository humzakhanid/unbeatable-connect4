public class Choices
{
    //leave this at 5 initially. Once you get alpha-beta pruning to work, you can increase this to 7.
    //It MUST remain an odd number. DO NOT make it 6!!
    public static int maxDepth = 5;
   
    public static boolean humanChoice(Board board, String human, String ai)
    {
        if(Mouse.buttonJustPressed)
        {
         
            int col = (int)(Math.floor(Mouse.x/board.getSpotWidth()));
            int row = (int)(Math.floor(Mouse.y/board.getSpotHeight()));
            if(col >=0 && col < board.getSpots()[0].length &&
                row >= 0 && row < board.getSpots().length)
            {
                int emptyRow = -1;
                for(int i = board.getSpots().length - 1; i >=0; i--)
                {
                    if( board.getSpot(i, col).equals(""))
                    {
                        emptyRow = i;
                        break;
                    }
                }
                if(emptyRow != -1)
                {
                    board.setSpot(emptyRow,col, human);
                    return true;
                }
            }
        }

        return false;
    }
   
   
   
   
    public static boolean aiChoice(Board board, String human, String ai)
    {
        //replace this with real code. This just plays in a random location
        int bestScore = Integer.MIN_VALUE;
       
        int move = -1;
       
        for(int col = 0; col < board.getNumOfColumns(); col++)
        {
            if (board.getSpot(0, col).equals(""))
            {
                int row = board.placeChip(col, ai);
                if(checkWinner(board).equals(ai))
                {
                    return true;
                }
                board.setSpot(row, col, "");
            }
        }
       
        for(int col = 0; col < board.getNumOfColumns(); col++)
        {
            if(board.getSpot(0, col).equals(""))
            {
                int row = board.placeChip(col, human);
                if(checkWinner(board).equals(human))
                {
                    board.setSpot(row, col, ai);
                    return true;
                }
                board.setSpot(row, col, "");
            }
        }
       
        for (int col = 0; col < board.getNumOfColumns(); col++)
        {
            if(board.getSpot(0, col).equals(""))
            {
                int row = board.placeChip(col, ai);
                int score = minimax(board, 0, false, human, ai);
                board.setSpot(row, col, "");
                if(score > bestScore)
                {
                    bestScore = score;
                    move = col;
                }
            }
        }
       
        board.placeChip(move, ai);
        return true;
    }
   
   


    public static String checkWinner(Board board)
    {
        for(int r = 0; r < board.getNumOfRows(); r++)
        {
            for(int c = 0; c < board.getNumOfColumns(); c++)
            {
                String currSpot = board.getSpot(r, c);
                if(!currSpot.equals(""))
                {
                    if(c + 3 < board.getNumOfColumns()) //hor.
                    {
                        if(currSpot.equals(board.getSpot(r, c+1)) && currSpot.equals(board.getSpot(r, c+2)) && currSpot.equals(board.getSpot(r, c+3)))
                        {
                            return currSpot;
                        }
                    }
                   
                    if(r + 3 < board.getNumOfRows()) //vert.
                    {
                        if(currSpot.equals(board.getSpot(r+1, c)) && currSpot.equals(board.getSpot(r+2, c)) && currSpot.equals(board.getSpot(r+3, c)))
                        {
                            return currSpot;
                        }
                    }
                   
                    if(r - 3 >= 0 && c + 3 < board.getNumOfColumns()) //Diag. NE
                    {
                        if(currSpot.equals(board.getSpot(r-1, c+1)) && currSpot.equals(board.getSpot(r-2, c+2)) && currSpot.equals(board.getSpot(r-3, c+3)))
                        {
                            return currSpot;
                        }
                    }
                   
                    if(r + 3 < board.getNumOfRows() && c + 3 < board.getNumOfColumns()) //Diag. SE
                    {
                        if(currSpot.equals(board.getSpot(r+1, c+1)) && currSpot.equals(board.getSpot(r+2, c+2)) && currSpot.equals(board.getSpot(r+3, c+3)))
                        {
                            return currSpot;
                        }
                    }
                }
            }
        }
       
        for(int r = 0; r < board.getNumOfRows(); r++)
        {
            for(int c = 0; c < board.getNumOfColumns(); c++)
            {
                if(board.getSpot(r, c).equals(""))
                {
                    return "";
                }
            }
        }
       
        return "tie";
    }
   
   
   
   
    public static int scoreTheBoard(Board board, String botPlayer, String humanPlayer)
    {
        int score = 0;
        for(int r = 0; r < board.getNumOfRows(); r++)
        {
            for(int c = 0; c < board.getNumOfColumns(); c++)
            {
                String currSpot = board.getSpot(r, c);
                if(!currSpot.equals(""))
                {
                    //hor.
                    if(c + 1 < board.getNumOfColumns() && currSpot.equals(board.getSpot(r, c+1)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 1;
                        }
                        else
                        {
                            score -= 1;
                        }
                    }
                    if(c + 2 < board.getNumOfColumns() && currSpot.equals(board.getSpot(r, c+1)) && currSpot.equals(board.getSpot(r, c+2)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 10;
                        }
                        else
                        {
                            score -= 10;
                        }
                    }
                   
                    //vert.
                    if(r + 1 < board.getNumOfRows() && currSpot.equals(board.getSpot(r+1, c)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 1;
                        }
                        else
                        {
                            score -= 1;
                        }
                    }
                    if(r + 2 < board.getNumOfRows() && currSpot.equals(board.getSpot(r+1, c)) && currSpot.equals(board.getSpot(r+2, c)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 10;
                        }
                        else
                        {
                            score -= 10;
                        }
                    }
                   
                    //Diag. NE
                    if(r - 1 >= 0 && c + 1 < board.getNumOfColumns() && currSpot.equals(board.getSpot(r-1, c+1)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 1;
                        }
                        else
                        {
                            score -= 1;
                        }
                    }
                    if(r - 2 >= 0 && c + 2 < board.getNumOfColumns() && currSpot.equals(board.getSpot(r-1, c+1)) && currSpot.equals(board.getSpot(r-2, c+2)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 10;
                        }
                        else
                        {
                            score -= 10;
                        }
                    }
                   
                    //Diag. SE
                    if(r + 1 < board.getNumOfRows() && c + 1 < board.getNumOfColumns() && currSpot.equals(board.getSpot(r+1, c+1)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 1;
                        }
                        else
                        {
                            score -= 1;
                        }
                    }
                    if(r + 2 < board.getNumOfRows() && c + 2 < board.getNumOfColumns() && currSpot.equals(board.getSpot(r+1, c+1)) && currSpot.equals(board.getSpot(r+2, c+2)))
                    {
                        if(currSpot.equals(botPlayer))
                        {
                            score += 10;
                        }
                        else
                        {
                            score -= 10;
                        }
                    }
                }
            }
        }
       
        return score;
    }
   
   
   
   
   
    public static int minimax(Board board,
                              int depth,
                              boolean isMaximizing,
                              String human,
                              String ai)
    {
        String result = checkWinner(board);
        if(result.equals("ai"))
        {
            return 1000 - depth;
        }
        else if(result.equals("human"))
        {
            return -1000 + depth;
        }
        else if(result.equals("tie"))
        {
            return 0;
        }
       
        if(depth >= maxDepth)
        {
            int score = scoreTheBoard(board, ai, human);
            if(isMaximizing)
            {
                return score;
            }
            return -1 * score;
        }
       
        if(isMaximizing)
        {
            int highestScore = Integer.MIN_VALUE;
            for(int col = 0; col < board.getNumOfColumns(); col++)
            {
                if(board.getSpot(0, col).equals(""))
                {
                    int row = board.placeChip(col, ai);
                    int score = minimax(board, depth+1, false, human, ai);
                    board.setSpot(row, col, "");
                    highestScore = Math.max(highestScore, score);
                }
            }
            return highestScore;
        }
        else
        {
            int lowestScore = Integer.MAX_VALUE;
            for(int col = 0; col < board.getNumOfColumns(); col++)
            {
                if(board.getSpot(0, col).equals(""))
                {
                    int row = board.placeChip(col, human);
                    int score = minimax(board, depth+1, true, human, ai);
                    board.setSpot(row, col, "");
                    lowestScore = Math.min(lowestScore, score);
                }
            }
            return lowestScore;
        }
    }
}