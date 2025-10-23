package com.pluralsight;

public class Card {
    private String suit;
    private String value;
    private boolean isFaceUp;

    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
        this.isFaceUp = false;
    }

    public String getSuit() {
        // only return the suit if the card is face up
        if (isFaceUp) {
            return suit;
        } else {
            return "#";
        }
    }

    public String getValue() {
        // only return the value if the card is face up
        if (isFaceUp) {
            // this is the string value of the card (A, K, Q, J, 10, 9, ...)
            return value;
        } else {
            return "#";
        }
    }

    public int getPointValue() {
        int points;
        if (isFaceUp) {
            switch (value) {
                case "A":
                    points = 11;
                    break;

                case "10", "J", "Q", "K":
                    points = 10;
                    break;

                case "9":
                    points = 9;
                    break;

                case "8":
                    points = 8;
                    break;

                case "7":
                    points = 7;
                    break;

                case "6":
                    points = 6;
                    break;

                case "5":
                    points = 5;
                    break;

                case "4":
                    points = 4;
                    break;

                case "3":
                    points = 3;
                    break;

                case "2":
                    points = 2;
                    break;

                default:
                    System.out.println("Invalid card value" + value);
                    points = 0; // anything else is worth 0
                    break;
            }
        } else {
            points = 0; // hidden cards are worth 0
        }

        return points;
    }

    public boolean isFaceUp() {
        return isFaceUp;
    }

    public void flip() {
        isFaceUp = !isFaceUp;
    }

    @Override
    public String toString() {
        return "Card{" +
                "isFaceUp=" + isFaceUp +
                ", suit='" + suit + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}
