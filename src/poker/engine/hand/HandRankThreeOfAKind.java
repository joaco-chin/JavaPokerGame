package poker.engine.hand;

import poker.engine.card.Card;

import java.util.List;

public class HandRankThreeOfAKind extends HandRankOnePair{

    public HandRankThreeOfAKind(List<Card> cardList){
        super(cardList);
    }

    public HandRankType getRankType(){
        return HandRankType.THREE_OF_A_KIND;
    }

    public int compareTo(HandRankThreeOfAKind other){
        return super.compareTo(other);
    }
}
