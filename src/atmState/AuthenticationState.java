package atmState;

import atm.Atm;
import user.Card;

public class AuthenticationState extends AtmState{
    String pin;

    public AuthenticationState(Atm atm) {
        super(atm);
        this.pin="";

    }

    @Override
    public void enterPin(String enteredKey)
    {
        this.pin+=enteredKey;
    }

    @Override
    public void pressOk()
    {
        if(this.authenticate())
        {
            this.atm.updateState(new SelectAnOperationState(this.atm));
        }
        else
        {
            this.atm.makeItIdel();
        }
    }


    public Boolean  authenticate()
    {
      return  this.atm.getCard().verifyPin(pin);
    }
}
