import java.util.ArrayList;
//Uriel Perez Marquez
public class AdministradorContable {
    private final ArrayList<Ticket> tickets;
//Curiel Aranda Xochitl Valeria
    public AdministradorContable() {
        tickets = new ArrayList<>();
    }

    public void agregarTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public double calcularIngresos() {
        double total = 0;
        for (Ticket t : tickets) {
            if (t.getTipo().equalsIgnoreCase("Venta")) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularGastos() {
        double total = 0;
        for (Ticket t : tickets) {
            if (t.getTipo().equalsIgnoreCase("Gasto")) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularUtilidad() {
        return calcularIngresos() - calcularGastos();
    }
//uso exclusivamente educativo
    public void mostrarTickets() {
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }
}
