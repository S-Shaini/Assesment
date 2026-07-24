package service;
import model.Dealer;
import java.util.Random;

public class DealerService {

    public Dealer[] randomDealers(Dealer[] allDealers, int count){
        if (allDealers.length < count) {
            return allDealers;
        }
        Dealer[] selected = new Dealer[count];
        int[] chosenIndexes = new int[count];
        for (int i = 0; i < chosenIndexes.length; i++) {
            chosenIndexes[i] = -1;
        }

        Random random = new Random();
        int selectedCount = 0;

        while (selectedCount < count) {
            int randomIndex = random.nextInt(allDealers.length);

            boolean alreadyUsed = false;
            for (int i = 0; i < chosenIndexes.length; i++) {
                if (chosenIndexes[i] == randomIndex) {
                    alreadyUsed = true;
                }
            }

            if (!alreadyUsed) {
                chosenIndexes[selectedCount] = randomIndex;
                selected[selectedCount] = allDealers[randomIndex];
                selectedCount++;
            }
        }

        return selected;
    }

    public Dealer[] sortDealersByLocation(Dealer[] dealers) {
        Dealer[] sorted = new Dealer[dealers.length];
        for (int i = 0; i < dealers.length; i++) {
            sorted[i] = dealers[i];
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1; j++) {
                if (sorted[j].getLocation().compareTo(sorted[j + 1].getLocation()) > 0) {
                    Dealer temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        return sorted;
    }
}
