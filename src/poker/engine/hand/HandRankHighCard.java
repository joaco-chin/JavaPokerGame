package poker.engine.hand;

import poker.engine.card.Card;
import java.util.List;

public class HandRankHighCard extends HandRank {
    public HandRankType getRankType(){
        return HandRankType.HIGH_CARD;
    }

    public HandRankHighCard(List<Card> cardList){
        super(cardList);
    }
}
