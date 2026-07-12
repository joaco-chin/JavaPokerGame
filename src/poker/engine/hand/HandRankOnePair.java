package poker.engine.hand;

import poker.engine.card.Card;
import poker.engine.card.CardValue;

import java.util.*;

public class HandRankOnePair extends HandRank {

    protected Map<CardValue, Integer> valueMap = new HashMap<>();

    public HandRankOnePair(List<Card> cardList){
        super(cardList);
        for(Card card : cardList) {
            CardValue value = card.getValue();
            Integer valueCount = this.valueMap.getOrDefault(value, 0);
            this.valueMap.put(value, valueCount + 1);
        }
    }

    public HandRankType getRankType(){
        return HandRankType.ONE_PAIR;
    }

    public int compareTo(HandRankOnePair other) {
        List<Map.Entry<CardValue, Integer>> entryList =
                new ArrayList<>(this.valueMap.entrySet());

        List<Map.Entry<CardValue, Integer>> otherEntryList =
                new ArrayList<>(other.valueMap.entrySet());

        entryList.sort(Map.Entry.comparingByValue());
        entryList.reversed();
        otherEntryList.sort(Map.Entry.comparingByValue());
        otherEntryList.reversed();

        int handDiff = entryList.getFirst().getKey().getValue()
                - otherEntryList.getFirst().getKey().getValue();
        if(handDiff == 0) {
            handDiff = super.compareTo(other);
        }

        return handDiff;
    }
}
