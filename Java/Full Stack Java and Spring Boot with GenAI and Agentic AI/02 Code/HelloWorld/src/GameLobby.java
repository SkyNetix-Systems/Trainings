public class GameLobby {
    static void main() {
        int playerAge = 18;
        int coins = 120;
        int entryFees = 5;
        boolean isBanned = false;

        int coinsAfterEntry = coins - entryFees;
        boolean hasEnoughCoins = coins >= entryFees;
        boolean isAdult = playerAge >= 18;

        boolean canPlayerEnter = isAdult && hasEnoughCoins && !isBanned;

        System.out.println(canPlayerEnter);

        double playerScore = 87.8;
        int roundedScore = (int) playerScore;

        System.out.println(roundedScore);
    }
}











