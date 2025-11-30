package atmState;

import atm.Atm;
import user.Card;

public class IdelAtmState extends AtmState{


    public IdelAtmState(Atm atm) {
        super(atm);
    }

    @Override
    public void insertCard(Card card)
    {
        System.out.println("Card inserted!");
        this.atm.insertCard(card);
        this.atm.updateState(new AuthenticationState(this.atm));
    }
}
