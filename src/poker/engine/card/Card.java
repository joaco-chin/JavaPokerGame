package poker.engine.card;

public class Card implements Comparable<Card>{
    private CardValue value;
    private CardSuite suite;

    public Card(CardValue value, CardSuite suite) {
        this.value = value;
        this.suite = suite;
    }

    @Override
    public String toString() {
        return this.value.sign + " of " + this.suite.toString();
    }

    @Override
    public boolean equals(Object obj) {

        if(obj == null) {
            return false;
        }

        if(this.getClass() != obj.getClass()) {
            return false;
        }

        final Card other = (Card)obj;

        return this.suite == other.suite && this.value == other.value;
    }

    public int compareTo(Card other) {
        return this.value.value - other.value.value;
    }

    public CardValue getValue() {
        return this.value;
    }

    public CardSuite getSuite() {
        return this.suite;
    }
}
