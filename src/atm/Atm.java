package atm;

import atmState.AtmState;
import atmState.IdelAtmState;
import user.Card;
import user.User;

import java.util.ArrayList;
import java.util.List;

public class Atm {
    AtmState atmState;
    List<NOTETYPE> notes=new ArrayList<>();
    Card card;

    public Atm()
    {
        this.atmState=new IdelAtmState(this);
    }

    public AtmState getCurrentState()
    {
        return atmState;
    }

    public void insertCard(Card card)
    {
        this.card=card;
    }

    public void collectCard()
    {
        this.card=null;
    }
    public Card getCard()
    {
        return this.card;
    }
    public void updateState(AtmState newState)
    {
        this.atmState=newState;
    }

    public Double getTotalAvailAmount()
    {
     return notes.stream().mapToDouble(NOTETYPE::getCode).sum();
    }

    public void addListOfNotes(List<NOTETYPE> notes)
    {
        this.notes.addAll(notes);
    }

    public void addNote(NOTETYPE note)
    {
        this.notes.add(note);
    }

   public void makeItIdel()
   {
       this.atmState=new IdelAtmState(this);
   }
   
   public long countAvailableNotesForNoteType(NOTETYPE notetype)
   {
       return this.notes.stream().filter(notetype1->notetype1.equals(notetype)).count();
   }

   public void withDrawNote(NOTETYPE note)
   {
       notes.remove(note);
   }


    @Override
    public String toString() {
        return "Atm{" +
                "atmState=" + atmState +
                ", notes=" + notes +
                '}';
    }
}
