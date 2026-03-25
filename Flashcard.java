/*
Gitasri Dintakurthi, Sharanya Chandra, Amaya Noor Memon, Valerie Fu, Navya Stuti, Varshaa Thangeswaran
Period 2
March 24th, 2026
 */

public class Flashcard {
    private String front;
    private String back;
    private int level; // level 1-5 for SRS

    public Flashcard () {
        front = "";
        back = "";
        level = 1;
    }

    public Flashcard(String front, String back) {
        this.front = front;
        this.back = back;
        level = 1;
    }

    public String getFront() { return front; }
    public String getBack() { return back; }
    public int getLevel() { return level; }

    public void setFront(String front) { this.front = front; }
    public void setBack(String back) { this.back = back; }
    public void setLevel(int level) { this.level = level; }

    public void review(boolean correct) {
        if (correct && level < 5) level++;
        else if (!correct && level > 1) level--;
    }

    public String toString() {
        return "Front: " + front + "\nBack: " + back + "\n";
    }
}