public class Maintainer extends User implements Observer {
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
    public void update(Object data) {
        if (data instanceof Ticket) {
            // do something
        } else {
            System.out.println("Maintainer didn't receive a Ticket");
        }
        throw new UnsupportedOperationException();
    }
}
