package poker.engine.hand;

import poker.engine.card.Card;

import java.util.List;

public class HandRankStraightFlush extends HandRankStraights{

    public HandRankStraightFlush(List<Card> cardList){
        super(cardList);
    }

    public HandRankType getRankType(){
        return HandRankType.STRAIGHT_FLUSH;
    }

    public int compareTo(HandRankStraightFlush other){
        return super.compareTo(other);
    }
}
