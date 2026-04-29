
package deckofcards_p5s7;

import java.util.Random;

public class Deckofcards_p5s7 {

    public static void main(String[] args) {
        Random rand = new Random();
        int[] deck = new int[52];
        
        for(int i =0; i< deck.length;i++){
            deck[i] = i;
        }
        
    String[] suits= {"Clubs", "Diamonds", "Hearts", "Spades"};
    String[] ranks= {"Ace", "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack", "Queen", "King"};
    
    for(int i=0; i<4;i++){
     int index =rand.nextInt(52-i);
     
     int temp =deck[index];
     deck[index]= deck[51-1];
     deck[51-i]=temp;
     
     int cardnumber =temp;
     String suit = suits[cardnumber/13];
     String rank= ranks[cardnumber%13];
     
        System.out.println("Card " + (i + 1) + ": " + rank + " of " + suit);
    }
  }
}
