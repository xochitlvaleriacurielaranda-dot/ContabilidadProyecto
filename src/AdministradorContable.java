import java.util.ArrayList;

public class AdministradorContable {
    private final ArrayList<ArrayList<Tickets>> tickets;

    public AdministradorContable() {
        tickets = new ArrayList<>();
    }

    public void agregarTicket(Tickets ticket) {
        tickets.add(tickets);
    }

    public double calcularIngresos() {
        double total = 0;
        for (ArrayList<Tickets> t : tickets) {
            if (t.getTipo().equalsIgnoreCase("Venta")) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularGastos() {
        double total = 0;
        for (ArrayList<Tickets> t : tickets) {
            if (t.getTipo().equalsIgnoreCase("Gasto")) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularUtilidad() {
        return calcularIngresos() - calcularGastos();
    }

    public void mostrarTickets() {
        for (ArrayList<Tickets> t : tickets) {
            System.out.println(t);
        }
    }
}
