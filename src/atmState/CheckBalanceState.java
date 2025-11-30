package atmState;

import atm.Atm;

public class CheckBalanceState extends WithDrawlState{
    Boolean wantToPrintMiniStatement=false;
    public CheckBalanceState(Atm atm) {
        super(atm);
    }

    @Override
    public void wantToPrintMiniStatement()
    {
        this.wantToPrintMiniStatement=true;
    }

    @Override
    public void showBalance()
    {
        System.out.println("your current balance is:"+this.atm.getCard().getBankAccount().getBalance());
    }

    @Override
    protected void printMiniStatement()
    {
        System.out.println("Your miniStatement:"+"   "+this.atm.getCard().getBankAccount());
    }
}
