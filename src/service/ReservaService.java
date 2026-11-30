package service;

import model.Cliente;
import model.Quarto;
import model.Reserva;

import java.util.ArrayList;

public class ReservaService {
	private ArrayList<Reserva> reservas = new ArrayList<Reserva>();
	
	public ArrayList<Reserva> listarReservas(){
		return reservas;
	}

	public Reserva pesquisarReserva(int codigo){
		for(Reserva r : reservas){
			if(r.getCodigo() == codigo){
				return r;
			}
		}
		return null;
	}

	public Reserva realizarReserva(Cliente cliente, Quarto quarto, int quantidadeDiarias){
		Reserva reserva = new Reserva(gerarCodigoReserva(), cliente, quarto, quantidadeDiarias);
		reservas.add(reserva);
		quarto.setDisponivel(false);
		return reserva;
	}
	
	public Reserva cancelarReservaPorCodigo(int codigo){
		for (Reserva r : reservas){
			if (r.getCodigo() == codigo){
				reservas.remove(r);
				return r;
			}
		}
		return null;
	}
	
	private int gerarCodigoReserva() {
	    int maiorCodigo = 0;

	    for (Reserva reserva : reservas) {
	        if (reserva.getCodigo() > maiorCodigo) {
	            maiorCodigo = reserva.getCodigo();
	        }
	    }

	    return maiorCodigo + 1;
	}
}
