public class Maintainer extends User {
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
}
