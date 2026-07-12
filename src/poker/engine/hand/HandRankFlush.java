package poker.engine.hand;

import poker.engine.card.Card;

import java.util.List;

public class HandRankFlush extends HandRank {
    public HandRankFlush(List<Card> cardList){
        super(cardList);
    }

    public HandRankType getRankType() {
        return HandRankType.FLUSH;
    }
}
