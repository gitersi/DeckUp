/*
Gitasri Dintakurthi, Sharanya Chandra, Amaya Noor Memon, Valerie Fu, Navya Stuti, Varshaa Thangeswaran
Period 2
March 24th, 2026
 */

import java.util.ArrayList;

public class Folder {
    private String name;
    private ArrayList<Deck> folder;

    public Folder () {
        name = "Untitled Folder";
        folder = new ArrayList<>();
    }

    public Folder (String name) {
        this.name = name;
        folder = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Deck> getFolder() {
        return folder;
    }

    public Deck getDeck(int position) {
        return folder.get(position);
    }

    public int getSize() {
        return folder.size();
    }

    public void addDeck(Deck deck) {
        folder.add(deck);
    }

    public void addDeck(int position, Deck deck) {
        folder.add(position, deck);
    }

    public void removeDeck(int position) {
        folder.remove(position);
    }

    public String toString() {
        String output = name + "\n";
        output += folder.size() + " decks\n\n";
        for (Deck deck : folder) {
            output += deck.getName() + "\n";
        }
        return output;
    }
}