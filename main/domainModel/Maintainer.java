package main.domainModel;

public class Maintainer extends User implements Observer<Ticket> {
    private Ticket currentTicket;

    public Maintainer(int id, String name, String surname) {
        super(id, name, surname);
    }

    public void getNewTicket() {
        throw new UnsupportedOperationException();
    }

    public Ticket getCurrentTicket() {
        return currentTicket;
    }

    public void setCurrentTicket(Ticket currentTicket) {
        this.currentTicket = currentTicket;
    }

    @Override
    public void update(Ticket data) {
        throw new UnsupportedOperationException();
    }
}
