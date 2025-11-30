import atm.Atm;
import atm.AtmRoom;
import atm.NOTETYPE;
import atm.OPERATIONTYPE;
import atmState.AtmState;
import user.BankAccount;
import user.Card;
import user.User;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   static AtmRoom atmRoom;
   static Card card;


    public static void main(String[] args) {
         initializeSetup();
          Atm atm=atmRoom.getAtm();


        try {
            AtmState atmState=atm.getCurrentState();
            atmState.insertCard(card);

//            System.out.println("1");
            atmState=atm.getCurrentState();
            atmState.enterPin("1");
            atmState.enterPin("2");
            atmState.enterPin("3");
            atmState.enterPin("4");
            atmState.pressOk();
            System.out.println("2");

            atmState=atm.getCurrentState();
            atmState.chooseOneOperation(OPERATIONTYPE.WITHDRAWAL);
            System.out.println("3");

            atmState=atm.getCurrentState();
            System.out.println("atmState:"+atmState);
            atmState.enterAmount(2000.0);
            System.out.println("yyy");
            atmState.wantToPrintMiniStatement();
            System.out.println("yyyy:"+atmState);
            atmState.pressOk();
//
            System.out.println("4");

            atmState=atm.getCurrentState();
            System.out.println("atmState:"+atmState);
            System.out.println("returned money:"+atmState.getMoney());
            System.out.println("ATM:"+atm);

        } catch (Exception e) {
            System.out.println("message:"+e.getMessage());
        }

    }
    public static  void initializeSetup()
    {
        BankAccount bankAccount=new BankAccount("BOB",5000.0);
//        System.out.println("11");
         Main.card=new Card("123456","1234","0-0-0",bankAccount);
//        System.out.println("12");
        User user=new User("john");
        user.setCard(card);
        user.setBankAccount(bankAccount);
//        System.out.println("13");
        List<NOTETYPE> notes=new ArrayList<>();
        notes.add(NOTETYPE.TWOTHOUSAND);
        notes.add(NOTETYPE.TWOTHOUSAND);
        notes.add(NOTETYPE.ONETHOUSAND);
        notes.add(NOTETYPE.ONETHOUSAND);
        notes.add(NOTETYPE.FIVEHUNDRED);
        Atm atm= new Atm();
        atm.addListOfNotes(notes);
//        System.out.println("14");
        Main.atmRoom=new AtmRoom(atm);
        atmRoom.userEnter(user);
//        System.out.println("15");
    }
}