public class Card {
    private String rank;
    private String suit;

    public Card() {
    }

    public Card(String newRank, String newSuit) {
        rank = newRank;
        suit = newSuit;
    }

    public String getCardType() {
        return rank.concat(suit);

    }

    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

}
