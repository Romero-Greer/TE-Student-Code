package com.techelevator.draw;

public class Card {
    // fields
    private String rank;
    private String suit;
    private boolean faceUp = true;

    // constructors
    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Card(String rank, String suit, boolean faceUp) {
        this.rank = rank;
        this.suit = suit;
        this.faceUp = faceUp;
    }

    // getters/setters
    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    public void setSuit(String suit) {
        this.suit = suit;
    }

    public boolean isFaceUp() {
        return faceUp;
    }


    // methods
    public void flip() {
        this.faceUp = !this.faceUp;
    }

}
