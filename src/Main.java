import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
                AdministradorContable admin = new AdministradorContable();
                int opcion;

                do {
                    System.out.println("\n--- MENÚ CONTABLE ---");
                    System.out.println("1. Registrar ticket");
                    System.out.println("2. Mostrar tickets");
                    System.out.println("3. Mostrar reporte contable");
                    System.out.println("4. Salir");
                    System.out.print("Opción: ");
                    opcion = sc.nextInt();
                    sc.nextLine();

                    switch (opcion) {
                        case 1:
                            System.out.print("Fecha: ");
                            String fecha = sc.nextLine();

                            System.out.print("Concepto: ");
                            String concepto = sc.nextLine();

                            System.out.print("Monto: ");
                            double monto = sc.nextDouble();
                            sc.nextLine();

                            System.out.print("Tipo (Venta/Gasto): ");
                            String tipo = sc.nextLine();

                            admin.agregarTicket(new Tickets(fecha, concepto, monto, tipo));
                            System.out.println("✅ Ticket registrado");
                            break;

                        case 2:
                            admin.mostrarTickets();
                            break;

                        case 3:
                            System.out.println("Ingresos: $" + admin.calcularIngresos());
                            System.out.println("Gastos: $" + admin.calcularGastos());
                            System.out.println("Utilidad: $" + admin.calcularUtilidad());
                            break;
                    }
                } while (opcion != 4);

                System.out.println("Programa finalizado");
            }
        }