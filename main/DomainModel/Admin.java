import java.util.List;

public class Admin extends User {
    private List<Maintainer> maintainers;

    public Admin(int id, String name, String surname, List<Maintainer> maintainers) {
        super(id, name, surname);
        this.maintainers = maintainers;
    }

    public void createTask() {
        throw new UnsupportedOperationException();
    }

    public void createTicket() {
        notifyMaintainers();
        throw new UnsupportedOperationException();
    }

    private void notifyMaintainers() {
        throw new UnsupportedOperationException();
    }
}
