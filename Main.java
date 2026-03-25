/*
Gitasri Dintakurthi, Sharanya Chandra, Amaya Noor Memon, Valerie Fu, Navya Stuti, Varshaa Thangeswaran
Period 2
March 24th, 2026
 */

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Folder> folders = new ArrayList<>();
        notes myNotes = new notes(); // your notes class
        boolean running = true;

        System.out.println("Welcome to DeckUp!");

        while (running) {
            System.out.println("\nMain Menu:\n1. Folders\n2. Find Website\n3. Note Taking\n4. Exit");
            System.out.print("Select option: ");
            String mainOption = input.nextLine();

            switch(mainOption) {
                case "1":
                    folderMenu(input, folders);
                    break;
                case "2":
                    showWebsites();
                    break;
                case "3":
                    noteMenu(input, myNotes);
                    break;
                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ===== Folder Menu =====
    public static void folderMenu(Scanner input, ArrayList<Folder> folders) {
        boolean inFolderMenu = true;

        while (inFolderMenu) {
            System.out.println("\nFolder Menu:\n1. Create Folder\n2. Open Folder\n3. Delete Folder\n4. Back");
            System.out.print("Select option: ");
            String option = input.nextLine();

            switch(option) {
                case "1":
                    System.out.print("Enter folder name: ");
                    String fname = input.nextLine();
                    folders.add(new Folder(fname));
                    System.out.println("Folder \"" + fname + "\" created!");
                    break;
                case "2":
                    if (folders.size() == 0) {
                        System.out.println("No folders available.");
                        break;
                    }
                    listFolders(folders);
                    System.out.print("Select folder number: ");
                    int fIndex = Integer.parseInt(input.nextLine()) - 1;
                    if (fIndex >= 0 && fIndex < folders.size()) {
                        deckMenu(input, folders.get(fIndex));
                    } else {
                        System.out.println("Invalid folder number.");
                    }
                    break;
                case "3":
                    if (folders.size() == 0) {
                        System.out.println("No folders to delete.");
                        break;
                    }
                    listFolders(folders);
                    System.out.print("Select folder number to delete: ");
                    int delIndex = Integer.parseInt(input.nextLine()) - 1;
                    if (delIndex >= 0 && delIndex < folders.size()) {
                        System.out.println("Folder \"" + folders.get(delIndex).getName() + "\" deleted.");
                        folders.remove(delIndex);
                    } else {
                        System.out.println("Invalid folder number.");
                    }
                    break;
                case "4":
                    inFolderMenu = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public static void listFolders(ArrayList<Folder> folders) {
        System.out.println("Folders:");
        for (int i = 0; i < folders.size(); i++) {
            System.out.println((i + 1) + ". " + folders.get(i).getName());
        }
    }

    // ===== Deck Menu =====
    public static void deckMenu(Scanner input, Folder folder) {
        boolean inDeckMenu = true;

        while (inDeckMenu) {
            System.out.println("\nDeck Menu for folder \"" + folder.getName() + "\":\n1. Create Deck\n2. Open Deck\n3. Delete Deck\n4. List Decks\n5. Back");
            System.out.print("Select option: ");
            String option = input.nextLine();

            switch(option) {
                case "1":
                    System.out.print("Enter deck name: ");
                    String dname = input.nextLine();
                    folder.addDeck(new Deck(dname));
                    System.out.println("Deck \"" + dname + "\" created!");
                    break;
                case "2":
                    if (folder.getSize() == 0) {
                        System.out.println("No decks available.");
                        break;
                    }
                    listDecks(folder);
                    System.out.print("Select deck number: ");
                    int dIndex = Integer.parseInt(input.nextLine()) - 1;
                    if (dIndex >= 0 && dIndex < folder.getSize()) {
                        flashcardMenu(input, folder.getDeck(dIndex));
                    } else {
                        System.out.println("Invalid deck number.");
                    }
                    break;
                case "3":
                    if (folder.getSize() == 0) {
                        System.out.println("No decks to delete.");
                        break;
                    }
                    listDecks(folder);
                    System.out.print("Select deck number to delete: ");
                    int delIndex = Integer.parseInt(input.nextLine()) - 1;
                    if (delIndex >= 0 && delIndex < folder.getSize()) {
                        System.out.println("Deck \"" + folder.getDeck(delIndex).getName() + "\" deleted.");
                        folder.removeDeck(delIndex);
                    } else {
                        System.out.println("Invalid deck number.");
                    }
                    break;
                case "4":
                    listDecks(folder);
                    break;
                case "5":
                    inDeckMenu = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public static void listDecks(Folder folder) {
        System.out.println("Decks in folder \"" + folder.getName() + "\":");
        for (int i = 0; i < folder.getSize(); i++) {
            System.out.println((i + 1) + ". " + folder.getDeck(i).getName());
        }
    }

    // ===== Flashcard Menu =====
    public static void flashcardMenu(Scanner input, Deck deck) {
        boolean inCardMenu = true;

        while (inCardMenu) {
            System.out.println("\nFlashcard Menu for deck \"" + deck.getName() + "\":\n1. Create Card\n2. Edit Card\n3. Review Cards (SRS)\n4. Delete Card\n5. List Cards\n6. Back");
            System.out.print("Select option: ");
            String option = input.nextLine();

            switch(option) {
                case "1":
                    System.out.print("Enter card front (question): ");
                    String front = input.nextLine();
                    System.out.print("Enter card back (answer): ");
                    String back = input.nextLine();
                    deck.addFlashcard(new Flashcard(front, back));
                    System.out.println("Card added!");
                    break;
                case "2":
                    if (deck.getSize() == 0) { System.out.println("No cards to edit."); break; }
                    listCards(deck);
                    System.out.print("Select card number to edit: ");
                    int eIndex = Integer.parseInt(input.nextLine()) - 1;
                    if (eIndex >= 0 && eIndex < deck.getSize()) {
                        Flashcard card = deck.getFlashcard(eIndex);
                        System.out.print("New front (leave empty to keep \"" + card.getFront() + "\"): ");
                        String newFront = input.nextLine();
                        if (!newFront.isEmpty()) card.setFront(newFront);
                        System.out.print("New back (leave empty to keep \"" + card.getBack() + "\"): ");
                        String newBack = input.nextLine();
                        if (!newBack.isEmpty()) card.setBack(newBack);
                        System.out.println("Card updated!");
                    } else { System.out.println("Invalid card number."); }
                    break;
                case "3":
                    reviewDeck(input, deck); // SRS-based review
                    break;
                case "4":
                    if (deck.getSize() == 0) { System.out.println("No cards to delete."); break; }
                    listCards(deck);
                    System.out.print("Select card number to delete: ");
                    int delIndex = Integer.parseInt(input.nextLine()) - 1;
                    if (delIndex >= 0 && delIndex < deck.getSize()) {
                        System.out.println("Card deleted: " + deck.getFlashcard(delIndex).getFront());
                        deck.removeFlashcard(delIndex);
                    } else { System.out.println("Invalid card number."); }
                    break;
                case "5":
                    listCards(deck);
                    break;
                case "6":
                    inCardMenu = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public static void listCards(Deck deck) {
        System.out.println("Cards in deck \"" + deck.getName() + "\":");
        for (int i = 0; i < deck.getSize(); i++) {
            System.out.println((i + 1) + ". " + deck.getFlashcard(i).getFront() + " (Level " + deck.getFlashcard(i).getLevel() + ")");
        }
    }

    // ===== SRS Review =====
    public static void reviewDeck(Scanner input, Deck deck) {
        if (deck.getSize() == 0) {
            System.out.println("No cards to review.");
            return;
        }

        ArrayList<Flashcard> reviewList = new ArrayList<>();
        for (int i = 0; i < deck.getSize(); i++) {
            Flashcard card = deck.getFlashcard(i);
            int weight = 6 - card.getLevel(); // level 1 = 5x, level 5 = 1x
            for (int w = 0; w < weight; w++) reviewList.add(card);
        }

        Collections.shuffle(reviewList);

        for (Flashcard card : reviewList) {
            System.out.println("Q: " + card.getFront());
            input.nextLine();
            System.out.println("A: " + card.getBack());
            System.out.print("Did you remember it? (y/n): ");
            String ans = input.nextLine();
            if (ans.equalsIgnoreCase("y")) card.review(true);
            else card.review(false);
            System.out.println("Card Level: " + card.getLevel() + "\n");
        }

        System.out.println("Review session finished!");
    }

    // ===== Notes Menu =====
    public static void noteMenu(Scanner input, notes myNotes) {
        boolean inNotes = true;
        while (inNotes) {
            System.out.println("\nNote Taking Menu:\n1. Add Note\n2. View Notes\n3. Back");
            System.out.print("Select option: ");
            String noteOption = input.nextLine();

            switch(noteOption) {
                case "1":
                    System.out.println("Enter your note (type 'stop' on a new line to finish):");
                    while (true) {
                        String line = input.nextLine();
                        if (line.equalsIgnoreCase("stop")) break;
                        myNotes.addNotes(line);
                    }
                    System.out.println("Note added!");
                    break;
                case "2":
                    System.out.println("Your notes:");
                    myNotes.printNotes();
                    break;
                case "3":
                    inNotes = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ===== Show Websites =====
    public static void showWebsites() {
        System.out.println("Here are some resources that can help you: " +
                "\n These sites are great for any subject: " +
                "\n  https://www.khanacademy.org/" +
                "\n  https://scholar.google.com/" +
                "\n English: " +
                "\n  https://www.grammarly.com/" +
                "\n  https://www.cliffsnotes.com/" +
                "\n  https://www.litcharts.com/" +
                "\n  https://www.sparknotes.com/" +
                "\n Math: https://tutorial.math.lamar.edu/" +
                "\n  https://www.geogebra.org/" +
                "\n  https://www.desmos.com/" +
                "\n Science: " +
                "\n  https://www.bozemanscience.com/" +
                "\n  https://www.biointeractive.org/" +
                "\n  https://www.youtube.com/channel/UCEWpbFLzoYGPfuWUMFPSaoA " +
                "\n History: " +
                "\n  https://www.britannica.com/" +
                "\n  https://www.history.com/" +
                "\n  https://www.nationalgeographic.com/history");
    }
}