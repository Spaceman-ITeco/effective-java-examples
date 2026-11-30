package org.effectivejava.examples.chapter09.item58new;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class ForEachDoubleArrays {
    public ForEachDoubleArrays(Suit suit, Rank rank) {
        this.suit=suit;
        this.rank=rank;
    }
    Suit suit;
    Rank rank;
    enum Suit { CLUB, DIAMOND, HEART, SPADE }
    enum Rank { ACE, DEUCE, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT,
        NINE, TEN, JACK, QUEEN, KING }

    static Collection<Suit> suits = Arrays.asList(Suit.values());
    static Collection<Rank> ranks = Arrays.asList(Rank.values());

    public static void main(String[] args) {
        List<ForEachDoubleArrays> deck = new ArrayList<>();
        // Preferred idiom for nested iteration on collections and arrays
        for (Suit suit : suits)
            for (Rank rank : ranks)
                deck.add(new ForEachDoubleArrays(suit, rank));
            
    }

}
