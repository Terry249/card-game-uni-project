import java.util.ArrayList;

public class StackOfCards {
    private ArrayList<Card> cardList = new ArrayList<>();

    public StackOfCards() {
    }

    public void addCard(Card newCard) {
        cardList.add(newCard);
    }

    public void printStack() {
        for (Card c : cardList) {
            System.out.println(c.getCardType());
        }
    }

    /*
    public String printCard(int cardPosition){
        return cardList.get(cardPosition).getCardType();
    }

     */

    public int length() {
        return (cardList.size());

    }

    public ArrayList<Card> getCardList() {
        return cardList;
    }

    public void addCardLists(ArrayList<Card> previousPile) {
        cardList.addAll(previousPile);
    }


}
