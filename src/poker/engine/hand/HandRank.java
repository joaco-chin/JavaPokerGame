package poker.engine.hand;

import poker.engine.card.Card;
import java.util.*;

public abstract class HandRank implements Comparable<HandRank> {
    protected List<Card> cardList;

    public HandRank(List<Card> cardList){
        this.cardList = cardList;
    }

    public int compareTo(HandRank other) {
        Card maxCard = Collections.max(this.cardList);
        Card otherMaxCard = Collections.max(other.cardList);

        return maxCard.compareTo(otherMaxCard);
    }

    public abstract HandRankType getRankType();

    @Override
    public String toString(){
        return getRankType().name();
    }
}
