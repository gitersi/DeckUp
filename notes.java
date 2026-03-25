/*
Gitasri Dintakurthi, Sharanya Chandra, Amaya Noor Memon, Valerie Fu, Navya Stuti, Varshaa Thangeswaran
Period 2
March 24th, 2026
 */

import java.util.ArrayList;

public class notes {
    private ArrayList<String> allNotes;

    public notes(){
        allNotes = new ArrayList<>();
    }

    public void addNotes(String a){
        allNotes.add(a);
    }

    public void printNotes(){
        if(allNotes.isEmpty()){
            System.out.println("No notes yet.");
        } else {
            for(String a : allNotes){
                System.out.println(a);
            }
        }
    }
}