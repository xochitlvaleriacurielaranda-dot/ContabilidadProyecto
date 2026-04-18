public class Ticket {
    private final String fecha;
    private final String concepto;
    private final double monto;
    private final String tipo; // Venta o Gasto
//CurielArandaXochitlValeria
    public Ticket(String fecha, String concepto, double monto, String tipo) {
        this.fecha = fecha;
        this.concepto = concepto;
        this.monto = monto;
        this.tipo = tipo;
    }
//Uriel Perez Marquez
    public double getMonto() {
        return monto;
    }
//uso exclusivamente educativo
    public String getTipo() {
        return tipo;
    }

    public String toString() {
        return fecha + " | " + concepto + " | $" + monto + " | " + tipo;
    }
}
