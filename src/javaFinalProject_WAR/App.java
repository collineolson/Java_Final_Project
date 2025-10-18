package javaFinalProject_WAR;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Deck deck = new Deck();
		Player player1 = new Player("Player 1");
		Player player2 = new Player("Player 2");
		
		deck.shuffle();
		System.out.println("Shuffling deck...");
		
		
		// Draw 52 cards, giving 1 card to a player each time
		System.out.println("Distributing player hands...");
		 for (int i = 0; i < 52; i++) {
	            if (i % 2 == 0) {
	                player1.draw(deck);
	            } else {
	                player2.draw(deck);
	            }
	        }
		
		//Runs flip method 26 times
		  for (int i = 0; i < 26; i++) {
	            Card card1 = player1.flip();
	            Card card2 = player2.flip();

	            System.out.println("Round " + (i + 1) + ": ");
	            System.out.println(player1.getName() + " plays ");
	            card1.describe();
	            System.out.println(player2.getName() + " plays ");
	            card2.describe();

	            if (card1.getValue() > card2.getValue()) {
	                player1.incrementScore();
	                System.out.println(player1.getName() + " wins the round.");
	            } else if (card2.getValue() > card1.getValue()) {
	                player2.incrementScore();
	                System.out.println(player2.getName() + " wins the round.");
	            } else {
	                System.out.println("It's a tie! No points awarded.");
	            }
	        }
		  
		  //Comparing final scores
		  int score1 = player1.getScore();
		  int score2= player2.getScore();
		  
		  if (score1 > score2) {
	            System.out.println("Player 1 wins the game with a score of " + score1);
	        } else if (score2 > score1) {
	            System.out.println("Player 2 wins the game with a score of " + score2);
	        } else {
	            System.out.println("It's a tie! Both players scored " + score1);
	        }
	}

}
