package poker.engine.hand;

import poker.engine.card.*;
import java.util.*;

public class Hand implements Comparable<Hand> {
    public static final int PAIR_SIZE = 2;
    public static final int THREE_OF_KIND_SIZE = 3;
    public static final int FOUR_OF_A_KIND_SIZE = 4;
    public static final int HAND_MAX_SIZE = 5;

    private List<Card> cardList = new ArrayList<>(HAND_MAX_SIZE);
    private HandRank handRank;

    public void setHandRank(){
        if(isOnePair(this.cardList)){
            this.handRank = new HandRankOnePair(List.copyOf(this.cardList));
            if(isTwoPair(this.cardList)){
                this.handRank = new HandRankTwoPair(List.copyOf(this.cardList));
            }
            else if(isFullHouse(this.cardList)){
                this.handRank = new HandRankFullHouse(List.copyOf(this.cardList));
            }
        }
        else if(isThreeOfAKind(this.cardList)){
            this.handRank = new HandRankThreeOfAKind(List.copyOf(this.cardList));
        }
        else if(isFourOfAKind(this.cardList)){
            this.handRank = new HandRankFourOfAKind(List.copyOf(this.cardList));
        }
        else if(isStraightFlush(this.cardList)){
            this.handRank = new HandRankStraightFlush(List.copyOf(this.cardList));
        }
        else if(isColor(this.cardList)){
            this.handRank = new HandRankFlush(List.copyOf(this.cardList));
        }
        else if(isStraight(this.cardList)){
            this.handRank = new HandRankStraights(List.copyOf(this.cardList));
        }
        else if(isRoyalFlush(this.cardList)){
            this.handRank = new HandRankRoyalFlush(List.copyOf(this.cardList));
        }
        else{
            this.handRank = new HandRankHighCard(List.copyOf(this.cardList));
        }
    }

    public HandRank getHandRank(){
        return this.handRank;
    }

    public List<Card> getCards(){
        return List.copyOf(this.cardList);
    }

    public static boolean isOnePair(List<Card> hand) {
        Map<CardValue, Integer> handValueDict = new HashMap<>();

        for(Card card : hand){
            CardValue value = card.getValue();
            int valueCount = handValueDict.getOrDefault(value, 0);
            handValueDict.put(value, valueCount + 1);
        }

        return handValueDict.containsValue(Hand.PAIR_SIZE);
    }

    public static boolean isTwoPair(List<Card> hand) {
        Map<CardValue, Integer> handValueDict = new HashMap<>();

        for(Card card : hand){
            CardValue value = card.getValue();
            int valueCount = handValueDict.getOrDefault(value, 0);
            handValueDict.put(value, valueCount + 1);
        }

        return handValueDict.containsValue(Hand.PAIR_SIZE) && handValueDict.size() == 3;
    }

    public static boolean isThreeOfAKind(List<Card> hand){
        Map<CardValue, Integer> handValueDict = new HashMap<>();

        for(Card card : hand){
            CardValue value = card.getValue();
            int valueCount = handValueDict.getOrDefault(value, 0);
            handValueDict.put(value, valueCount + 1);
        }

        return handValueDict.containsValue(Hand.THREE_OF_KIND_SIZE);
    }

    public static boolean isFourOfAKind(List<Card> hand){
        Map<CardValue, Integer> handValueDict = new HashMap<>();

        for(Card card : hand){
            CardValue value = card.getValue();
            int valueCount = handValueDict.getOrDefault(value, 0);
            handValueDict.put(value, valueCount + 1);
        }

        return handValueDict.containsValue(Hand.FOUR_OF_A_KIND_SIZE);
    }

    public static boolean isFullHouse(List<Card> hand){
        Map<CardValue, Integer> handValueDict = new HashMap<>();

        for(Card card : hand){
            CardValue value = card.getValue();
            int valueCount = handValueDict.getOrDefault(value, 0);
            handValueDict.put(value, valueCount + 1);
        }

        return handValueDict.containsValue(Hand.PAIR_SIZE)
                && handValueDict.containsValue(Hand.THREE_OF_KIND_SIZE);
    }

    public static boolean isColor(List<Card> hand) {
        List<CardSuite> suiteList = new ArrayList<>();
        for(Card card : hand){
            suiteList.add(card.getSuite());
        }
        Iterator<CardSuite> suiteIterator = suiteList.iterator();
        CardSuite currentSuite = suiteIterator.next();
        CardSuite nextSuite;
        boolean iscolor = true;

        while(suiteIterator.hasNext() && iscolor){
            nextSuite = suiteIterator.next();
            iscolor = currentSuite.equals(nextSuite);
            currentSuite = nextSuite;
        }

        return iscolor;
    }

    public static boolean isStraight(List<Card> hand) {
        List<Card> sortedHand = new LinkedList<>(hand);
        Collections.sort(sortedHand);

        Iterator<Card> cardIterator = sortedHand.iterator();
        CardValue currentValue = cardIterator.next().getValue();
        CardValue nextValue;
        int valueDiff = 1;

        while(cardIterator.hasNext() && valueDiff == 1){
            nextValue = cardIterator.next().getValue();
            valueDiff = Math.abs(currentValue.compareTo(nextValue));
            currentValue = nextValue;
        }

        return valueDiff == 1;
    }

    public static boolean isStraightFlush(List<Card> hand) {
        return isColor(hand) && isStraight(hand);
    }

    public static boolean isRoyalFlush(List<Card> hand) {
        if(hand.getFirst().getValue() == CardValue.TEN
        && hand.getLast().getValue() == CardValue.ACE){
            return isStraightFlush(hand);
        }
        return false;
    }

    public void addCard(Card card) throws IllegalArgumentException {
        if(card == null){
            throw new IllegalArgumentException("Card cannot be null");
        }

        if(this.cardList.size() == Hand.HAND_MAX_SIZE){
            throw new IllegalArgumentException("The hand is full");
        }

        this.cardList.add(card);
        setHandRank();
    }

    public int compareTo(Hand other){
        int handRankDiff = this.handRank.getRankType().ordinal()
                - other.handRank.getRankType().ordinal();

        if(handRankDiff == 0) {
            handRankDiff = this.handRank.compareTo(other.handRank);
        }

        return handRankDiff;
    }

    @Override
    public String toString(){
        return "Hand = " + this.cardList.toString();
    }
}
