package app;

import model.Reserva;
import service.SistemaReservas;

public class Main {
    public static void main(String[] args) {

        SistemaReservas sistema = new SistemaReservas();

        // Crear reservas
        Reserva r1 = new Reserva(1,"Carlos Pérez", "2025-12-10",2);
        Reserva r2 = new Reserva(2,"Ana Gómez", "2025-12-12",3);

        // Agregar reservas al sistema
        sistema.agregarReserva(r1);
        sistema.agregarReserva(r2);

        // Uso de setter
        r1.setCliente("Rodolfo Junior Ruidiaz Beleño /Actualizado/");

        // Listar
        System.out.println("--RESERVAS INICIALES--");
        sistema.listarReservas();

        // Mostrar total
        System.out.println("Total de reservas:" + sistema.contarReservas());
        System.out.println();

        // Intentar eliminar (con try/catch)
        try {
            sistema.eliminarReserva(2);  // existe
            sistema.eliminarReserva(99); // NO existe
        } catch (Exception e) {
            System.out.println("ERROR:" + e.getMessage());
        }

        // Estado final
        System.out.println("\n--RESERVAS FINALES--");
        sistema.listarReservas();

        System.out.println("Total final:" + sistema.contarReservas());
    }
}