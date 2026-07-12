package poker.engine.hand;

import poker.engine.card.Card;

import java.util.List;

public class HandRankFourOfAKind extends HandRankOnePair{
    public HandRankFourOfAKind(List<Card> cardList){
        super(cardList);
    }

    public HandRankType getRankType() {
        return HandRankType.FOUR_OF_A_KIND;
    }

    public int compareTo(HandRankFourOfAKind other){
        return super.compareTo(other);
    }
}
