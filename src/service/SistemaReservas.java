package service;

import model.Reserva;
import java.util.ArrayList;

public class SistemaReservas {

    private ArrayList<Reserva> reservas;

    public SistemaReservas() {
        reservas = new ArrayList<>();
    }

    public void agregarReserva(Reserva r) {
        reservas.add(r);
    }

    public void eliminarReserva(int id) {
        boolean eliminado = false;

        for (Reserva r : reservas) {
            if (r.getId() == id) {
                reservas.remove(r);
                System.out.println("Reserva con ID" + id + "eliminado satifactoriamente");
                eliminado = true;
                break;
            }
        }

        if (!eliminado) {
            throw new RuntimeException("No existe una reserva con ID:" + id);
        }
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas");
            return;
        }

        System.out.println("--LISTA DE RESERVAS--");
        for (Reserva r : reservas) {
            r.mostrarInfo();
        }
    }

    public int contarReservas() {
        return reservas.size();
    }
}

