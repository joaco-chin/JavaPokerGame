package poker.engine.handtest;

import org.junit.jupiter.api.Test;
import poker.engine.card.Card;
import poker.engine.card.CardSuite;
import poker.engine.card.CardValue;
import poker.engine.hand.Hand;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HandTest {
    @Test
    public void testAdd(){
        Hand hand = new Hand();
        Hand otherHand = new Hand();

        hand.addCard(new Card(CardValue.TWO, CardSuite.CLUBS));
        hand.addCard(new Card(CardValue.SIX, CardSuite.CLUBS));
        hand.addCard(new Card(CardValue.FIVE, CardSuite.CLUBS));
        hand.addCard(new Card(CardValue.FOUR, CardSuite.CLUBS));
        hand.addCard(new Card(CardValue.THREE, CardSuite.CLUBS));

        otherHand.addCard(new Card(CardValue.TWO, CardSuite.CLUBS));
        otherHand.addCard(new Card(CardValue.SIX, CardSuite.CLUBS));
        otherHand.addCard(new Card(CardValue.FIVE, CardSuite.CLUBS));
        otherHand.addCard(new Card(CardValue.FOUR, CardSuite.CLUBS));
        otherHand.addCard(new Card(CardValue.THREE, CardSuite.CLUBS));

        System.out.println(hand.toString());
        System.out.println(hand.getHandRank());
    }
}
