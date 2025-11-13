import java.util.Collections;

public class Deck extends StackOfCards {
    private Card[] cardNum = new Card[52];
    private String suit;
    private String rank;

    public Deck() {
        super();
    }

    public void buildDeck() {

        for (int i = 1; i < 5; i++) {
            int counter = 0;
            if (i == 1) {
                suit = "s";
            }
            if (i == 2) {
                suit = "h";
            }
            if (i == 3) {
                suit = "c";
            }
            if (i == 4) {
                suit = "d";
            }
            for (int j = 1; j < 14; j++) {
                if (j == 1) {
                    rank = "a";
                } else if (j == 11) {
                    rank = "j";
                } else if (j == 12) {
                    rank = "q";
                } else if (j == 13) {
                    rank = "k";
                } else if (j == 10) {
                    rank = "t";
                } else {
                    rank = Integer.toString(j);
                }
                counter++;
                addCard(cardNum[counter] = new Card(rank, suit));
            }
        }
    }

    public void shuffleDeck() {
        Collections.shuffle(getCardList());
    }


    public void removeTopCard() {
        getCardList().removeLast();
    }

}
