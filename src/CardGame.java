import java.util.Random;

public class CardGame
{
    public static final int NUMCARDS = 52;
    public int[] cardLoc = new int[NUMCARDS];
    public String[] suitName = {"hearts", "clubs", "spades", "diamonds"};
    public String[] rankName = {"Ace", "Two", "Three", "Four", "Five", "Six",
            "Seven", "Eight", "Nine", "Ten", "Jack",
            "Queen", "King"};
    public String[] locations = {"deck", "player", "computer"};
    public final int DECK = 0;
    public final int PLAYER = 1;
    public final int COMP = 2;

    // campo propio, no parte del código dado: generador de números aleatorios
    private Random rand = new Random();

    public static void main(String[] args)
    {
        new CardGame();
    } // end main

    public CardGame()
    {
        clearDeck();
        for (int i = 0; i < 5; i++)
        {
            assignCard(PLAYER);
            assignCard(COMP);
        } // end for loop
        showDeck();
        showHand(PLAYER);
        showHand(COMP);
    } // end constructor

    // Pone todas las 52 cartas de vuelta en el mazo (DECK)
    public void clearDeck()
    {
        for (int i = 0; i < NUMCARDS; i++)
        {
            cardLoc[i] = DECK;
        }
    }

    // Convierte un número de carta (0-51) en su nombre, ej. "Six of diamonds"
    public String cardName(int cardNum)
    {
        int suit = cardNum / 13;    // división entera: 0-3
        int rank = cardNum % 13;    // módulo: 0-12
        return rankName[rank] + " of " + suitName[suit];
    }

    // Busca una carta al azar que siga en el mazo, y se la asigna a "location"
    public void assignCard(int location)
    {
        int cardNum;
        do
        {
            cardNum = rand.nextInt(NUMCARDS);   // número aleatorio entre 0 y 51
        }
        while (cardLoc[cardNum] != DECK);      // repite si esa carta ya fue repartida

        cardLoc[cardNum] = location;
    }

    // Muestra las 52 cartas con su nombre y en qué ubicación está cada una
    public void showDeck()
    {
        for (int i = 0; i < NUMCARDS; i++)
        {
            System.out.println(i + ") " + cardName(i) + ": " + cardLoc[i]);
        }
    }

    // Muestra solo las cartas que pertenecen a una ubicación (PLAYER o COMP)
    public void showHand(int location)
    {
        System.out.println();
        System.out.println("Cards for " + locations[location] + ":");
        for (int i = 0; i < NUMCARDS; i++)
        {
            if (cardLoc[i] == location)
            {
                System.out.println(cardName(i));
            }
        }
    }
} // end class def