package withDrawHandler;

import atm.Atm;
import atm.NOTETYPE;

import java.util.HashMap;
import java.util.List;

public abstract class WithDrawHandler {
    WithDrawHandler nextWithDrawHandler;

    public WithDrawHandler(WithDrawHandler nextWithDrawHandler)
    {
        this.nextWithDrawHandler=nextWithDrawHandler;
    }

    public void setNextWithDrawHandler(WithDrawHandler nextWithDrawHandler)
    {
        this.nextWithDrawHandler=nextWithDrawHandler;
    }

    public HashMap<NOTETYPE, Double> handle(Double requiredAmount, Atm atm)
    {
        if(this.nextWithDrawHandler!=null)
          return this.nextWithDrawHandler.handle(requiredAmount,atm);
        else
            return new HashMap<>();
    }

}
