package org.example.GameState;

/**
 * Score system of the rewards
 * */
public class ScoreSystem {
    private int totalScore = 0;
    private int kidsRescued = 0;
    private int belongingCollected = 0;
    private int debrisHit = 0;
    private final GameStateSelector gameState;

    private final int CHILD_SCORE = 10;
    private final int BELONGING_SCORE = 20;
    private final int childrenInMap = 10;

    /**
     * Constructor for the score system
     * @param gameState state of the game for the conditions of winning and losing
     */
    public ScoreSystem(GameStateSelector gameState) {
        this.gameState = gameState;
    }

    /**
     * Checks if all the kids in the maps were rescued
     * If kids rescued are more or equal than children in map then gameWon
     * */
    public void checkWinning() {
        if (kidsRescued >= childrenInMap) {
            gameState.setCurrentGameStateGameWon();
        }
    }

    /**
     * Rewards for rescuing a kid
     * Increment the kid count and add points to the current score
     * Checks after setting score and incrementing the kid count if they win
     * */
    public void rewardForKid() {
        kidsRescued++;
        totalScore = totalScore + CHILD_SCORE;
    }

    /**
     * Rewards for picking up a belonging
     * Increment the belonging collected to keep record
     * Increment the current score with the special score of getting a belonging
     * */
    public void rewardForBelonging() {
        belongingCollected++;
        totalScore = totalScore + BELONGING_SCORE;
    }

    /**
     * penalty for the player hiting the Debris
     * Increment the debrisHit to keep record
     * Decrement the current score by 10 
     */
    public void penaltyForDebris() {
        debrisHit++;
        totalScore = totalScore - 10;
    }

    /**
     * Gets the player total score
     * @return the total Score
     * */
    public int getTotalScore() {
        return totalScore;
    }

    /**
     * Gets the number of kids rescued
     * @return the number of kids rescued
     */
    public int getKidsRescued() {
        return kidsRescued;
    }

    /**
     * Gets the number of belongings collected
     * @return the number of belongings collected
     */
    public int getBelongingCollected() {
        return belongingCollected;
    }

    /**
     * Gets the number of debris hit
     * @return the number of debris hit
     */
    public int getDebrisHit() {
        return debrisHit;
    }
}
