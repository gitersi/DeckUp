/*
Gitasri Dintakurthi, Sharanya Chandra, Amaya Noor Memon, Valerie Fu, Navya Stuti, Varshaa Thangeswaran
Period 2
March 24th, 2026
 */

import java.util.ArrayList;

public class Deck {
    private String name;
    private ArrayList<Flashcard> deck;

    public Deck () {
        name = "Untitled Deck";
        deck = new ArrayList<>();
    }

    public Deck (String name) {
        this.name = name;
        deck = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Flashcard> getDeck() {
        return deck;
    }

    public Flashcard getFlashcard(int position) {
        return deck.get(position);
    }

    public int getSize() {
        return deck.size();
    }

    public void addFlashcard(Flashcard flashcard) {
        deck.add(flashcard);
    }

    public void addFlashcard(int position, Flashcard flashcard) {
        deck.add(position, flashcard);
    }

    public void removeFlashcard(int position) {
        deck.remove(position);
    }

    public String toString() {
        String output = name + "\n";
        output += deck.size() + " cards\n\n";
        for (Flashcard flashcard : deck) {
            output += flashcard + "\n";
        }
        return output;
    }
}