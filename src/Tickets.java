public class Tickets {
        private String fecha;
        private String concepto;
        private double monto;
        private String tipo; // Venta o Gasto

        public Tickets(String fecha, String concepto, double monto, String tipo) {
            this.fecha = fecha;
            this.concepto = concepto;
            this.monto = monto;
            this.tipo = tipo;
        }

        public double getMonto() {
            return monto;
        }

        public String getTipo() {
            return tipo;
        }

        public String toString() {
            return fecha + " | " + concepto + " | $" + monto + " | " + tipo;
        }
    }

