import java.util.Random;

public class RPS_Player {
    //  map paper to 0, scissors to 1, rock to 2
    private static final int  PAPER = 0;
    private static final int SCISSORS = 1;
    private static final int ROCK = 2;
    private final Random random = new Random();

    private int numberOfGamesWon;
    private int numberOfGamesPlayed;
    private int choice;
    private String name;

    public RPS_Player(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    /**
     * Returns the number of games played since a clear() was issued.
     * @return returns the number of games played.
     */
    public int getNumberOfGamesPlayed(){
        return numberOfGamesPlayed;
    }

    /**
     * Returns the number of games won since a clear() was issued.
     * @return returns the number of games won.
     */
    public int getNumberOfGamesWon(){
        return numberOfGamesWon;
    }

    /**
     * Returns the win percentage as number between 0 and 1.
     * @return win percentage as a double.
     */
    public double getWinPercentage(){
        if (numberOfGamesPlayed != 0) {
            return (double) numberOfGamesWon / numberOfGamesPlayed;
        }
        else {
            return 0.0;
        }
    }

    /**
     * Starts a new game.
     */
    public void clear(){
        numberOfGamesWon = 0;
        numberOfGamesPlayed = 0;
        choice = 0;
    }

    /**
     * This player challenges anotherPlayer whereby both players make a
     * random choice of rock, paper, scissors.  A reference to the winning
     * player is returned or null if there is a draw.
     * @param anotherPlayer an RPS_Player that this player is challenging.
     * @return Reference to the RPS_Player that won or a null if there is a draw
     */
    public RPS_Player challenge(RPS_Player anotherPlayer) {
        this.choice = this.random.nextInt(3);
        anotherPlayer.choice = anotherPlayer.random.nextInt(3);
        this.numberOfGamesPlayed++;
        anotherPlayer.numberOfGamesPlayed++;
        if (this.choice == anotherPlayer.choice) {
            return null;
        }
        switch (this.choice) {
            case PAPER: // paper
                if (anotherPlayer.choice == 1) { // scissors
                    anotherPlayer.numberOfGamesWon++;
                    return anotherPlayer;
                } else {
                    this.numberOfGamesWon++;
                    return this;
                }

            case SCISSORS:   //scissors
                if (anotherPlayer.choice == 0) { // paper
                    this.numberOfGamesWon++;
                    return this;
                } else {
                    anotherPlayer.numberOfGamesWon++;
                    return anotherPlayer;
                }

            case ROCK: // rock
                if (anotherPlayer.choice == 1) { //scissors
                    this.numberOfGamesWon++;
                    return this;
                } else {
                    anotherPlayer.numberOfGamesWon++;
                    return anotherPlayer;
                }

            default: //anything else
                return null;
        }

    }

    /**
     * This player challenges anotherPlayer whereby this player uses the previous
     * choice made and anotherPlayer makes a random choice of rock, paper, scissors.
     * A reference to the winning player is returned or null if there is a draw.
     * @param anotherPlayer an RPS_Player that this player is challenging.
     * @return Reference to the RPS_Player that won or a null if there is a draw
     */
    public RPS_Player keepAndChallenge(RPS_Player anotherPlayer) {
        anotherPlayer.choice = anotherPlayer.random.nextInt(3);
        this.numberOfGamesPlayed++;
        anotherPlayer.numberOfGamesPlayed++;
        if (this.choice == anotherPlayer.choice) {
            return null;
        }
        switch (this.choice) {
            case 0: // paper
                if (anotherPlayer.choice == 1) { // scissors
                    anotherPlayer.numberOfGamesWon++;
                    return anotherPlayer;
                } else {
                    this.numberOfGamesWon++;
                    return this;
                }

            case 1:   //scissors
                if (anotherPlayer.choice == 0) { // paper
                    this.numberOfGamesWon++;
                    return this;
                } else {
                    anotherPlayer.numberOfGamesWon++;
                    return anotherPlayer;
                }

            case 2: // rock
                if (anotherPlayer.choice == 1) { //scissors
                    this.numberOfGamesWon++;
                    return this;
                } else {
                    anotherPlayer.numberOfGamesWon++;
                    return anotherPlayer;
                }

            default:
                return null;
            }
        }
    }
