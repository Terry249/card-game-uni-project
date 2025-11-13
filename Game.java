/**
 * The Game of patience main class
 *
 * @author Chris Loftus and Lynda Thomas
 * @version 2.0
 */

import java.io.*;
import java.util.*;

import javafx.application.Application;
import javafx.stage.Stage;
import uk.ac.aber.dcs.cs12320.cards.gui.javafx.CardTable;


public class Game extends Application {

    private static final String FILENAME = "data.txt";
    private CardTable cardTable;
    private final Deck gameDeck = new Deck();
    private Scanner in;
    private final ArrayList<String> names = new ArrayList<>();
    private final ArrayList<Integer> score = new ArrayList<>();
    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage stage) {
        cardTable = new CardTable(stage);
        Runnable commandLineTask = () -> {
            ArrayList<String> cardStrings = new ArrayList<>();
            in = new Scanner(System.in);
            String choice;
            System.out.println(" HELLO AND WELCOME TO CARD GAME ");

            ArrayList<StackOfCards> PlayArea = new ArrayList<>();
            gameDeck.buildDeck();
            try {
                storeTop10(names, score, FILENAME);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            System.out.println("pleas enter your name");
            String name = in.nextLine();


            do {
                printMenu();
                choice = in.nextLine().toUpperCase();
                switch (choice) {
                    case "1":

                        gameDeck.printStack();

                        break;
                    case "2":

                        gameDeck.shuffleDeck();

                        break;
                    case "3":

                        createNewPile(PlayArea);
                        updateBored(PlayArea, cardStrings);

                        break;
                    case "4":

                        makeMove(PlayArea, 1);
                        updateBored(PlayArea, cardStrings);

                        break;

                    case "5":

                        makeMove(PlayArea, 3);
                        updateBored(PlayArea, cardStrings);

                        break;
                    case "6":
                        amalgamate(PlayArea);
                        updateBored(PlayArea, cardStrings);
                        break;
                    case "7":

                        for (StackOfCards S : PlayArea) {
                            System.out.println(S.getCardList().getLast().getCardType());
                        }
                        updateBored(PlayArea, cardStrings);

                        break;
                    case "8":

                        autoMakeMove(1, PlayArea);
                        updateBored(PlayArea, cardStrings);

                        break;
                    case "9":

                        int count = in.nextInt();
                        autoMakeMove(count, PlayArea);
                        updateBored(PlayArea, cardStrings);

                        break;
                    case "10":
                        try {
                            loadTop10(FILENAME);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }


                        break;
                    case "11":


                        break;

                    case "Q":
                        if (gameDeck.length() == 0) {
                            int finalScore = PlayArea.size();
                            try {
                                save(FILENAME, names, score, finalScore, name);
                                System.out.println("score bored has been updated");
                                loadTop10(FILENAME);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }


                        } else {
                            System.out.println("thank you for playing you quit early but you finished with a score of");
                            System.out.println(PlayArea.size());
                        }

                        break;
                    default:
                        System.out.println("not a valid choice");
                }
            } while (!choice.equals("Q"));
            System.exit(0);

        };
        Thread commandLineThread = new Thread(commandLineTask);
        // This is how we start the thread.
        // This causes the run method to execute.
        commandLineThread.start();
    }


    public void printMenu() {
        System.out.println("1 - Print the pack out \n" + "2 - Shuffle \n" + "3 - Deal a card \n" + "4 - Make a move, move last pile onto previous one \n" + "5 - Make a move, move last pile back over two piles \n" + "6 - Amalgamate piles in the middle (by giving their numbers) \n" + "7 - Print the displayed cards on the command line \n" + "8 - Play for me once (if two possible moves, makes the ‘furthest’ move) \n" + "9 - Play for me many times \n" + "10 - Display top 10 results \n" + "Q - Quit);");
    }

    public Card playCard(Deck gameDeck) {
        return gameDeck.getCardList().getLast();

    }

    public void amalgamate(ArrayList<StackOfCards> playArea) {
        int pos2 = in.nextInt();
        int pos1 = in.nextInt();
        if ((playArea.size() > pos2 - pos1 && (pos2 - pos1 == 1 || pos2 - pos1 == 3)) && (playArea.get(pos1 - 1).getCardList().getLast().getRank().equals(playArea.get(pos2 - 1).getCardList().getLast().getRank()) || playArea.get(pos1 - 1).getCardList().getLast().getSuit().equals(playArea.get(pos2 - 1).getCardList().getLast().getSuit()))) {
            playArea.get(pos1 - 1).addCardLists(playArea.get(pos2 - 1).getCardList());
            playArea.remove(playArea.get(pos2 - 1));
        }
    }

    public void makeMove(ArrayList<StackOfCards> PlayArea, int type) {
        if (PlayArea.size() > type && (PlayArea.getLast().getCardList().getLast().getRank().equals(PlayArea.get(PlayArea.size() - type - 1).getCardList().getLast().getRank()) || PlayArea.getLast().getCardList().getLast().getSuit().equals(PlayArea.get(PlayArea.size() - type - 1).getCardList().getLast().getSuit()))) {
            PlayArea.get(PlayArea.size() - type - 1).addCardLists(PlayArea.getLast().getCardList());
            PlayArea.remove(PlayArea.getLast());
        }
    }

    public void autoMakeMove(int count, ArrayList<StackOfCards> PlayArea) {
        for (int i = 0; i < count; i++) {
            if (PlayArea.size() > 3 && (PlayArea.getLast().getCardList().getLast().getRank().equals(PlayArea.get(PlayArea.size() - 4).getCardList().getLast().getRank()) || PlayArea.getLast().getCardList().getLast().getSuit().equals(PlayArea.get(PlayArea.size() - 4).getCardList().getLast().getSuit()))) {
                PlayArea.get(PlayArea.size() - 4).addCardLists(PlayArea.getLast().getCardList());
                PlayArea.remove(PlayArea.getLast());
            } else if (PlayArea.size() > 1 && (PlayArea.getLast().getCardList().getLast().getRank().equals(PlayArea.get(PlayArea.size() - 2).getCardList().getLast().getRank()) || PlayArea.getLast().getCardList().getLast().getSuit().equals(PlayArea.get(PlayArea.size() - 2).getCardList().getLast().getSuit()))) {
                PlayArea.get(PlayArea.size() - 2).addCardLists(PlayArea.getLast().getCardList());
                PlayArea.remove(PlayArea.getLast());

            } else {
                createNewPile(PlayArea);
            }
            for (StackOfCards S : PlayArea) {
                System.out.println(S.getCardList().getLast().getCardType());
            }
        }

    }

    public void createNewPile(ArrayList<StackOfCards> currentPlayArea) {
        if (gameDeck.length() != 0) {
            StackOfCards pile = new StackOfCards();
            pile.addCard(playCard(gameDeck));
            gameDeck.removeTopCard();
            currentPlayArea.addLast(pile);
            System.out.println("\n" + currentPlayArea.getLast().getCardList().getLast().getCardType() + "\n");
        } else {
            System.out.println("out of cards in the deck");
        }


    }

    public void loadTop10(String fileName) throws IOException {
        Scanner infile = new Scanner(new FileReader(fileName));
        infile.useDelimiter("\r?\n|\r");
        for (int i = 0; i < 20; i++) {
            System.out.println(infile.next());
        }
        infile.close();
    }

    public void save(String fileName, ArrayList<String> names, ArrayList<Integer> scores, int newScore, String newName) throws IOException {
        PrintWriter outfile = new PrintWriter(new FileWriter(fileName));
        for (int i = 0; i < 10; i++) {
            if (newScore < scores.get(i)) {
                scores.add(i, newScore);
                scores.removeLast();
                names.add(i, newName);
                names.removeLast();


                for (int j = 1; j < 11; j++) {
                    outfile.println(names.get(j - 1));
                    outfile.println(scores.get(j - 1));
                }


                i = 10;
            }
        }

        outfile.close();
    }

    public void storeTop10(ArrayList<String> names, ArrayList<Integer> scores, String fileName) throws FileNotFoundException {
        Scanner infile = new Scanner(new FileReader(fileName));
        infile.useDelimiter("\r?\n|\r");
        for (int i = 0; i < 10; i++) {
            names.add(infile.next());
            scores.add(infile.nextInt());
        }


    }


    public void updateBored(ArrayList<StackOfCards> playArea, ArrayList<String> cardStrings) {

        cardStrings.clear();
        for (StackOfCards S : playArea) {
            //System.out.println(S.getCardList().getLast().getCardType());
            cardStrings.add(S.getCardList().getLast().getCardType().concat(".gif"));
        }
        cardTable.cardDisplay(cardStrings);
    }
}
