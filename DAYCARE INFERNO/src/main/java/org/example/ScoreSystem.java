package org.example;

/**
 * Score system of the rewards
 * */
public class ScoreSystem {
    private int totalScore = 0;
    private int kidsRescued = 0;
    private int belongingCollected = 0;
    private GameStateSelector gameState;

    /** Points player gets after rescuing a child*/
    private int rescuedChildrenScore = 10;
    /** Points player gets after picking up a belonging*/
    private int belongingScore = 20;
    /**Amount of children in the map*/
    private int childrenInMap = 10;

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
        totalScore = totalScore + rescuedChildrenScore;
        checkWinning();
    }

    /**
     * Rewards for picking up a belonging
     * Increment the belonging collected to keep record
     * Increment the current score with the special score of getting a belonging
     * */
    public void rewardForBelonging() {
        belongingCollected++;
        totalScore = totalScore + belongingScore;
    }

    /**
     * Gets the player total score
     * @return the total Score
     * */
    public int getTotalScore() {
        return totalScore;
    }

}
