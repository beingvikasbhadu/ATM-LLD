package withDrawHandler;

import atm.Atm;
import atm.NOTETYPE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoThousandWithDrawHandler extends WithDrawHandler{

    public TwoThousandWithDrawHandler(WithDrawHandler nextWithDrawHandler) {
        super(nextWithDrawHandler);
    }

    @Override
    public HashMap<NOTETYPE,Double> handle(Double requiredAmount, Atm atm)
    {

        long countAvailable2KNotes=atm.countAvailableNotesForNoteType(NOTETYPE.TWOTHOUSAND);

        if(countAvailable2KNotes*2000>=requiredAmount)
        {
            double numberOfNotes=(requiredAmount/2000);
            System.out.println("requiredAmount:"+requiredAmount);
            System.out.println("numberOfNotes:"+numberOfNotes);
            HashMap<NOTETYPE,Double> hashMap=new HashMap<>();
            hashMap.put(NOTETYPE.TWOTHOUSAND, numberOfNotes);


            System.out.println("Dekhte hai:"+hashMap.toString());
            return hashMap;
        }
        else
        {
            System.out.println("Yes we are in handle of two thousand:");
            // how many it can give
            HashMap<NOTETYPE,Double> hashMap=super.handle(requiredAmount-countAvailable2KNotes*2000,atm);
            System.out.println(hashMap.toString());
             hashMap.put(NOTETYPE.TWOTHOUSAND, (double) countAvailable2KNotes);
             return hashMap;
        }
    }
}
