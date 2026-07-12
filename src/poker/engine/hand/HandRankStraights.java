package poker.engine.hand;

import poker.engine.card.Card;

import java.util.Collections;
import java.util.List;

public class HandRankStraights extends HandRank {
    public HandRankStraights(List<Card> cardList){
        super(cardList);
    }

    public HandRankType getRankType(){
        return HandRankType.STRAIGHT;
    }

    public int compareTo(HandRankStraights other){
        int handDiff = Collections.min(this.cardList).compareTo(Collections.min(this.cardList));
        if(handDiff == 0) {
            handDiff = super.compareTo(other);
        }
        return handDiff;
    }
}
