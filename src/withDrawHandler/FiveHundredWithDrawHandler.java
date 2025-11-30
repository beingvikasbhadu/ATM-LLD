package withDrawHandler;

import atm.Atm;
import atm.NOTETYPE;

import java.util.HashMap;

public class FiveHundredWithDrawHandler extends WithDrawHandler{
    public FiveHundredWithDrawHandler(WithDrawHandler nextWithDrawHandler) {
        super(nextWithDrawHandler);
    }

    @Override
    public HashMap<NOTETYPE,Double> handle(Double requiredAmount, Atm atm)
    {

        long countAvailable500Notes=atm.countAvailableNotesForNoteType(NOTETYPE.FIVEHUNDRED);

        if(countAvailable500Notes*500>=requiredAmount)
        {
            double numberOfNotes=(requiredAmount/500);
            HashMap<NOTETYPE,Double> hashMap=new HashMap<>();
            hashMap.put(NOTETYPE.FIVEHUNDRED, numberOfNotes);
            return hashMap;
        }
        else
        {
            // how many it can give
            HashMap<NOTETYPE,Double> hashMap=super.handle(requiredAmount-countAvailable500Notes*500,atm);
            hashMap.put(NOTETYPE.FIVEHUNDRED, (double) countAvailable500Notes);
            return hashMap;
        }
    }
}
