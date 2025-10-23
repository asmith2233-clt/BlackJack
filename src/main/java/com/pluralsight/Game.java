package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Let's Play Blackjack!");

        System.out.print("Number of Playas: ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // consume newline

        ArrayList<String> playerNames = new ArrayList<>();
        ArrayList<Hand> playerHands = new ArrayList<>();

        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for Playas " + (i + 1) + ": ");
            String name = scanner.nextLine();
            playerNames.add(name);
            playerHands.add(new Hand());
        }

        Deck deck = new Deck();
        deck.shuffle();

        // Deal two cards to each player
        for (Hand hand : playerHands) {
            hand.deal(deck.deal());
            hand.deal(deck.deal());
        }

        // Display each hand
        for (int i = 0; i < numPlayers; i++) {
            playerHands.get(i).showHand(playerNames.get(i));
        }

        // Determine winner
        String winner = "";
        int bestScore = 0;
        for (int i = 0; i < numPlayers; i++) {
            int score = playerHands.get(i).getValue();
            if (score <= 21 && score > bestScore) {
                bestScore = score;
                winner = playerNames.get(i);
            }
        }

        if (winner.isEmpty()) {
            System.out.println("Oops! Sorry, there are not any winners !");
        } else {
            System.out.println( winner + " wins with a score of " + bestScore + "!");
        }

        scanner.close();
    }

}
