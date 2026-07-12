package poker.engine.hand;

import poker.engine.card.Card;

import java.util.List;

public class HandRankRoyalFlush extends HandRankStraights{

    public HandRankRoyalFlush(List<Card> cardList){
        super(cardList);
    }

    public HandRankType getRankType(){
        return HandRankType.ROYAL_FLUSH;
    }

    public int compareTo(HandRankRoyalFlush other) {
        return 0;
    }
}
