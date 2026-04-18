public class Tickets {
    private String fecha;
    private int folio;
    private String proveedor;
    private float monto;

    public Tickets(String fecha,int folio, String proveedor, float monto){
        this.fecha=fecha;
        this.folio=folio;
        this.proveedor=proveedor;
        this.monto=monto;
    }
    public String ToString()
    {
       return  "Ticket{" +
               "Fecha= '" + fecha +'\''+
               ", Folio= '" + folio +'\''+
               ", Monto= '" + monto +'\''+
               ", Proveedor= '" + proveedor;
    }
}
