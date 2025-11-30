package withDrawHandler;

import atm.Atm;
import atm.NOTETYPE;

import java.util.HashMap;

public class OneThousandWithDrawHandler extends WithDrawHandler{
    public OneThousandWithDrawHandler(WithDrawHandler nextWithDrawHandler) {
        super(nextWithDrawHandler);
    }

    @Override
    public HashMap<NOTETYPE,Double> handle(Double requiredAmount, Atm atm)
    {

        long countAvailable1KNotes=atm.countAvailableNotesForNoteType(NOTETYPE.ONETHOUSAND);

        if(countAvailable1KNotes*1000>=requiredAmount)
        {
            double numberOfNotes=(requiredAmount/1000);
            HashMap<NOTETYPE,Double> hashMap=new HashMap<>();
            hashMap.put(NOTETYPE.ONETHOUSAND, numberOfNotes);
            return hashMap;
        }
        else
        {
            // how many it can give
            HashMap<NOTETYPE,Double> hashMap=super.handle(requiredAmount-countAvailable1KNotes*1000,atm);
            hashMap.put(NOTETYPE.ONETHOUSAND, (double) countAvailable1KNotes);
            return hashMap;
        }
    }
}
