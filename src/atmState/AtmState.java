package atmState;

import atm.Atm;
import atm.NOTETYPE;
import atm.OPERATIONTYPE;
import user.Card;

import java.util.HashMap;

public abstract class AtmState {

    Atm atm;

    public AtmState(Atm atm)
    {
        this.atm=atm;
    }

    public void insertCard(Card card) throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void enterPin(String enteredKey) throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void chooseOneOperation(OPERATIONTYPE operationtype) throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void pressExit() throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void enterAmount(Double amount) throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void wantToPrintMiniStatement() throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void pressOk() throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public void showBalance() throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    protected void printMiniStatement() throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

    public HashMap<NOTETYPE,Double> getMoney() throws Exception
    {
        throw new Exception("oops! currently you can't perform this operation!");
    }

}
