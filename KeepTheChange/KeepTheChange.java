import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        Integer[] minCoins = new Integer[amount + 1];
        minCoins[0] = 0;

        for (int amountIndex = 1; amountIndex <= amount; amountIndex++) {
            for (Integer coin : coins) {
                if (amountIndex - coin >= 0) {
                    if (minCoins[amountIndex] == null) {
                        minCoins[amountIndex] = minCoins[amountIndex - coin] + 1;
                    }
                    minCoins[amountIndex] = Math.min(minCoins[amountIndex], minCoins[amountIndex - coin] + 1);
                }
            }
        }

        ArrayList<Integer> pickedCoins = new ArrayList<Integer>();
        while (amount > 0) {
            for (int coin : coins){
                if ((amount - coin >= 0) && minCoins[amount] == minCoins[amount - coin] + 1){
                    amount -= coin;
                    pickedCoins.add(coin);
                    break;
                }
            }
        }
        
        return pickedCoins;
    }
}