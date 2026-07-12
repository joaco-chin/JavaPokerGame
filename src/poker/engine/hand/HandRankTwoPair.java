package poker.engine.hand;

import poker.engine.card.Card;
import poker.engine.card.CardValue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HandRankTwoPair extends HandRank {

    protected Map<CardValue, Integer> valueMap = new HashMap<>();

    public HandRankTwoPair(List<Card> cardList){
        super(cardList);
        for(Card card : cardList) {
            CardValue cardValue = card.getValue();
            Integer valueCount = this.valueMap.getOrDefault(cardValue, 0);
            this.valueMap.put(cardValue, valueCount + 1);
        }
    }

    public HandRankType getRankType(){
        return HandRankType.TWO_PAIR;
    }

    public int compareTo(HandRankTwoPair other) {
        List<Map.Entry<CardValue, Integer>> entryList =
                new ArrayList<>(this.valueMap.entrySet());

        List<Map.Entry<CardValue, Integer>> otherEntryList =
                new ArrayList<>(other.valueMap.entrySet());

        entryList.sort(Map.Entry.<CardValue, Integer>comparingByValue()
                .thenComparing(Map.Entry.comparingByKey()));
        entryList.reversed();
        otherEntryList.sort(Map.Entry.<CardValue, Integer>comparingByValue()
                .thenComparing(Map.Entry.comparingByKey()));
        otherEntryList.reversed();

        int handDiff = entryList.getFirst().getKey().compareTo(otherEntryList.getFirst().getKey());
        if(handDiff == 0) {
            handDiff = entryList.get(1).getKey().compareTo(otherEntryList.get(1).getKey());
            if(handDiff == 0){
                handDiff = super.compareTo(other);
            }
        }

        return handDiff;
    }
}
