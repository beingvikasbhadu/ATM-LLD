package atmState;

import atm.Atm;
import atm.NOTETYPE;
import withDrawHandler.WithDrawHandler;
import withDrawHandler.WithDrawHandlerFactory;
import withDrawHandler.WithDrawHandlerType;

import java.util.HashMap;
import java.util.Map;

public class WithDrawlState extends AtmState{
    Double enteredAmount=0.0;
    Boolean wantToPrintMiniStatement=false;

    public WithDrawlState(Atm atm) {
        super(atm);
    }

    @Override
    public void enterAmount(Double amount)
    {
//        System.out.println("yupp!");
//        System.out.println("this.enteredAmount:"+this.enteredAmount);
        this.enteredAmount=this.enteredAmount*10+amount;
//        System.out.println("yupp!");

    }

    @Override
    public void wantToPrintMiniStatement()
    {
        this.wantToPrintMiniStatement=true;
    }

    @Override
    public void pressOk() throws Exception
    {
        System.out.println("aa gya press ok m!");
       // if atm does not have that much money
        System.out.println("ATM:"+this.atm);

        if(this.atm.getTotalAvailAmount()<enteredAmount)
        {
            throw new Exception("Soory!, Atm does not have this much money at time");
        }
        else

        {
            // if user does not have
            System.out.println("ATM:"+this.atm);
           Double availBalance= this.atm.getCard().getBankAccount().getBalance();
           System.out.println("availBalance:"+availBalance);
           if(availBalance<enteredAmount)
               throw new Exception("Sorry! you doesn't have this much amount in account at time");
           else
           {
              WithDrawHandler withDrawHandler= WithDrawHandlerFactory.getInstance(WithDrawHandlerType.DECREASEDORDER);
              System.out.println("withDrawHandler:"+withDrawHandler);

              HashMap<NOTETYPE,Double> hashMap= withDrawHandler.handle(this.enteredAmount,this.atm);
              // update banck account of user
              this.atm.getCard().getBankAccount().withdrawMoney(enteredAmount);
              // update atm cash

               for (Map.Entry<NOTETYPE, Double> entry : hashMap.entrySet()) {
                   for (int i = 0; i < entry.getValue().intValue(); i++) {
                       this.atm.withDrawNote(entry.getKey());
                   }
               }
              this.atm.updateState(new ReturnMoneyState(this.atm,hashMap,this.wantToPrintMiniStatement));
           }
        }
    }


}
