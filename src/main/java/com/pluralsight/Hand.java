package com.pluralsight;

import java.util.ArrayList;

public class Hand {

    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void deal(Card card) {
        cards.add(card);
    }

    public int getValue() {
        int total = 0;
        int aceCount = 0;

        // Flip cards up to calculate value
        for (Card card : cards) {
            if (!card.isFaceUp()) card.flip();
            total += card.getPointValue();
            if (card.getValue().equals("A")) aceCount++;
        }

        // Adjust Aces (count as 1 if total > 21)
        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    public void showHand(String playerName) {
        System.out.println(playerName + "'s hand:");
        for (Card card : cards) {
            card.flip();
            System.out.println(" - " + card);
        }
        System.out.println("Total value: " + getValue());
        System.out.println();
    }

    @Override
    public String toString() {
        return "Hand{" +
                "cards=" + cards +
                '}';
    }
}

