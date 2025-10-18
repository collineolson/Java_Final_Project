package javaFinalProject_WAR;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
	
	    private List<Card> cards = new ArrayList<>();

	    // Constructor: builds the full deck
	    public Deck() {
	        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
	        String[] ranks = {
	            "Two", "Three", "Four", "Five", "Six", "Seven",
	            "Eight", "Nine", "Ten", "Jack", "Queen", "King", "Ace"
	        };

	        for (int i = 0; i < ranks.length; i++) {
	            int value = i + 2; // values from 2 to 14
	            for (String suit : suits) {
	                String name = ranks[i] + " of " + suit;
	                cards.add(new Card(value, name));
	            }
	        }
	    }

	    // shuffle method
	    public void shuffle() {
	        Collections.shuffle(cards);
	    }

	    // draw method
	    public Card draw() {
	        if (!cards.isEmpty()) {
	            return cards.remove(0); // Remove and return top card
	        } else {
	            System.out.println("The deck is empty.");
	            return null;
	        }
	    }
}
