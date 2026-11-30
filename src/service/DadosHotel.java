
package service;

import model.*;
import java.util.ArrayList;

public class DadosHotel {

    private ArrayList<Cliente> clientes;
    private ArrayList<Quarto> quartos;
    private ArrayList<Reserva> reservas;

    public DadosHotel(
        ArrayList<Cliente> clientes,
        ArrayList<Quarto> quartos,
        ArrayList<Reserva> reservas
    ) {
        this.clientes = clientes;
        this.quartos = quartos;
        this.reservas = reservas;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Quarto> getQuartos() {
        return quartos;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
}
