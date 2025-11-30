package atm;

public enum NOTETYPE {
    TWOTHOUSAND(2000),
    ONETHOUSAND(1000),
    FIVEHUNDRED(500);

     final int code;

    NOTETYPE(int code) {
        this.code = code;
    }
    public int getCode()
    {
        return code;
    }

}
