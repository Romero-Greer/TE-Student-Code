package com.techelevator.draw;

import java.awt.*;

public class App {

    public static void main(String[] args) {

        Card myCard = new Card("Ace", "Spades");
        Card myCard2 = new Card("King", "Hearts", false);

//        myCard.rank = "Blah";

        String myCardRank = myCard.getRank();

        myCard.setSuit("Spades");

        String myCardSuit = myCard.getSuit();



        Deck pokerDeck = new Deck();

        pokerDeck.shuffleDeck();

        Card playerOneCard = pokerDeck.dealOneCard();
        Card playerTwoCard = pokerDeck.dealOneCard();
        Card playerThreeCard = pokerDeck.dealOneCard();

        System.out.println(playerOneCard.getRank());
        System.out.println(playerTwoCard.getRank());
        System.out.println(playerThreeCard.getRank());


        // Wooden Pencil

        WoodenPencil woodenPencil = new WoodenPencil(8, 1, Color.BLACK, "HB", 1.0);

        System.out.println("Pencil length: " + woodenPencil.getLength() + " inches");
        System.out.println("Pencil sharpness: " + woodenPencil.getSharpness());

        if (woodenPencil.write()) {
            System.out.println("Writing...");
        } else {
            System.out.println("Could not write");
        }

        System.out.println("Pencil length: " + woodenPencil.getLength() + " inches");
        System.out.println("Pencil sharpness: " + woodenPencil.getSharpness());

        if (woodenPencil.write()) {
            System.out.println("Writing...");
        } else {
            System.out.println("Could not write");
        }

        System.out.println("Pencil length: " + woodenPencil.getLength() + " inches");
        System.out.println("Pencil sharpness: " + woodenPencil.getSharpness());

        if (woodenPencil.sharpen()) {
            System.out.println("Sharpening...");
        } else {
            System.out.println("Could not sharpen");
        }

        System.out.println("Pencil length: " + woodenPencil.getLength() + " inches");
        System.out.println("Pencil sharpness: " + woodenPencil.getSharpness());

    }

}
