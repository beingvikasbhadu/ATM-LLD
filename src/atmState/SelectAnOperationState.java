package atmState;

import atm.Atm;
import atm.OPERATIONTYPE;
import user.Card;

public class SelectAnOperationState extends AtmState {
    public SelectAnOperationState(Atm atm) {
        super(atm);
    }

    @Override
    public void chooseOneOperation(OPERATIONTYPE operationtype) throws Exception
    {
        switch (operationtype)
        {
            case WITHDRAWAL:
                this.atm.updateState(new WithDrawlState(this.atm));
                break;
            case CHECKBALANCE:
                 this.atm.updateState(new CheckBalanceState(this.atm));
                 break;
            default:
                throw new Exception("Invalid operation type");
        }
    }
}
