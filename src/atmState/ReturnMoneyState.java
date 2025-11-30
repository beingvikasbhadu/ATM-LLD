package atmState;

import atm.Atm;
import atm.NOTETYPE;

import java.util.HashMap;

public class ReturnMoneyState extends AtmState {
    HashMap<NOTETYPE,Double> hashMap;
    Boolean wantToPrintMiniStatementOrNot;
    public ReturnMoneyState(Atm atm, HashMap<NOTETYPE,Double> hashMap, Boolean wantToPrintMiniStatementOrNot) throws Exception {
        super(atm);
        this.hashMap=hashMap;
        this.wantToPrintMiniStatementOrNot=wantToPrintMiniStatementOrNot;
        //getMoney(hashMap,wantToPrintMiniStatementOrNot);
    }

   @Override
    protected void printMiniStatement() throws Exception
    {
        System.out.println("Your miniStatement:"+"   "+this.atm.getCard().getBankAccount());
    }

    @Override
    public HashMap<NOTETYPE,Double> getMoney() throws Exception
    {
        if(wantToPrintMiniStatementOrNot)
            this.printMiniStatement();
        this.atm.makeItIdel();
        return hashMap;
    }

}
