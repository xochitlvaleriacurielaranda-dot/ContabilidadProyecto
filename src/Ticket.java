public class Ticket {
    private String fecha;
    private String concepto;
    private double monto;
    private String tipo; // Venta o Gasto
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
