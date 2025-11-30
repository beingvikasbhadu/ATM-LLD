package withDrawHandler;

public class WithDrawHandlerFactory {

    public static WithDrawHandler getInstance(WithDrawHandlerType withDrawHandlerType) throws Exception {
        switch (withDrawHandlerType)
        {
            case DECREASEDORDER:
                return new TwoThousandWithDrawHandler(new OneThousandWithDrawHandler(new FiveHundredWithDrawHandler(null)));
            case INCREASEDORDER:
                return new FiveHundredWithDrawHandler(new OneThousandWithDrawHandler(new TwoThousandWithDrawHandler(null)));
            default:
                throw new Exception("enter a valid WithDrawHanlderType!");
        }
    }
}
