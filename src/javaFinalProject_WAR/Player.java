package javaFinalProject_WAR;

import java.util.ArrayList;
import java.util.List;

public class Player {
	
	//Fields
	private List<Card> hand;
	private int score;
	private String name;
	
	//Constructor
	public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
        this.score = 0;
	}
	
	//Describes the player
	 public void describe() {
	        System.out.println("Player Name: " + name);
	        System.out.println("Score: " + score);
	        System.out.println("Hand:");
	        for (Card card : hand) {
	            card.describe();
	        }
	    }
	 
	 
	 //Flip method
	 public Card flip() {
	        if (!hand.isEmpty()) {
	            return hand.remove(0); // remove and return top card
	        } else {
	            return null; // or throw exception
	        }
	    }
	 
	 //Draw method
	 public void draw(Deck deck) {
	        Card drawnCard = deck.draw();
	        if (drawnCard != null) {
	            hand.add(drawnCard);
	        }
	    }
	 
	 //Increment score method
	 public void incrementScore() {
	        score++;
	    }
	 
	 //Name getter
	 public String getName() {
	        return name;
	    }
	 
	 //Score getter
	 public int getScore() {
		 return score;
	 }
}
