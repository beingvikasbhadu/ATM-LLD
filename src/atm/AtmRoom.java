package atm;

import user.User;

public class AtmRoom {
    User user;
    Atm atm;

    public AtmRoom(Atm atm)
    {
        this.atm=atm;
    }

    public void userEnter(User user)
    {
        this.user=user;
    }

    public void userLeave()
    {
        this.user=null;
    }

    public Atm getAtm()
    {
        return atm;
    }

    @Override
    public String toString() {
        return "AtmRoom{" +
                "user=" + user +
                ", atm=" + atm +
                '}';
    }
}
