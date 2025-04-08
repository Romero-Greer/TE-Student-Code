package com.techelevator.draw;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    // fields
    private List<Card> cards = new ArrayList<>();

    // constructor
    public Deck() {
        String[] ranks = { "Ace", "Two", "Three", "Four", "Five" };
        String[] suits = { "Hearts", "Diamonds", "Spades", "Clubs" };

        for (String rank : ranks) {
            for (String suit : suits) {
                Card card = new Card(rank, suit);
                cards.add(card);
            }
        }
    }

    public Deck(List<Card> cards) {
        this.cards = cards;
    }


    // methods
    public Card dealOneCard() {
        return cards.remove(cards.size() - 1); // remove the last card and return it
    }

    public void shuffleDeck() {
        Collections.shuffle(cards);
    }
}
