
package service;

import model.*;

import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class SaveAndLoad {

	// SALVAR DADOS
	public static void salvar(String caminho, ArrayList<Cliente> clientes, ArrayList<Quarto> quartos,
			ArrayList<Reserva> reservas) throws IOException {
		try (PrintWriter writer = new PrintWriter(new File(caminho))) {

			// CLIENTES
			writer.println("CLIENTES");
			writer.println(clientes.size());

			for (Cliente c : clientes) {
				writer.println(c.getNome());
				writer.println(c.getCpf());
				writer.println(c.getIdade());
				writer.println(c.getSexo());
			}

			// QUARTOS
			writer.println("QUARTOS");
			writer.println(quartos.size());

			for (Quarto q : quartos) {
				writer.println(q.getNumero());
				writer.println(q.getTipoQuarto().name());
				writer.println(q.getDiaria());
				writer.println(q.isDisponivel());
			}

			// RESERVAS
			writer.println("RESERVAS");
			writer.println(reservas.size());

			for (Reserva r : reservas) {
				writer.println(r.getCodigo());
				writer.println(r.getCliente().getCpf());
				writer.println(r.getQuarto().getNumero());
				writer.println(r.getQuantidadeDiarias());
				writer.println(r.getValorTotal());
			}
		}
	}

	// CARREGAR DADOS
	public static DadosHotel carregar(String caminho) throws IOException {

		ArrayList<Cliente> clientes = new ArrayList<>();
		ArrayList<Quarto> quartos = new ArrayList<>();
		ArrayList<Reserva> reservas = new ArrayList<>();

		try (Scanner reader = new Scanner(new File(caminho))) {

			// CLIENTES
			reader.nextLine(); // CLIENTES

			int quantidadeClientes = Integer.parseInt(reader.nextLine());

			for (int i = 0; i < quantidadeClientes; i++) {

				String nome = reader.nextLine();
				String cpf = reader.nextLine();
				int idade = Integer.parseInt(reader.nextLine());
				char sexo = reader.nextLine().charAt(0);

				clientes.add(new Cliente(nome, cpf, idade, sexo));
			}

			// QUARTOS
			reader.nextLine(); // QUARTOS

			int quantidadeQuartos = Integer.parseInt(reader.nextLine());

			for (int i = 0; i < quantidadeQuartos; i++) {

				int numero = Integer.parseInt(reader.nextLine());

				TipoQuarto tipo = TipoQuarto.valueOf(reader.nextLine());

				double diaria = Double.parseDouble(reader.nextLine());

				boolean disponivel = Boolean.parseBoolean(reader.nextLine());

				quartos.add(new Quarto(numero, tipo, diaria, disponivel));
			}

			// RESERVAS
			reader.nextLine(); // RESERVAS

			int quantidadeReservas = Integer.parseInt(reader.nextLine());

			for (int i = 0; i < quantidadeReservas; i++) {

				int codigo = Integer.parseInt(reader.nextLine());

				String cpfCliente = reader.nextLine();

				int numeroQuarto = Integer.parseInt(reader.nextLine());

				int quantidadeDiarias = Integer.parseInt(reader.nextLine());

				double valorTotal = Double.parseDouble(reader.nextLine());

				// Recuperar os objetos relacionados
				Cliente cliente = buscarCliente(clientes, cpfCliente);

				Quarto quarto = buscarQuarto(quartos, numeroQuarto);

				if (cliente == null || quarto == null) {
					throw new IOException("Cliente ou quarto da reserva não encontrado!");
				}

				Reserva reserva = new Reserva(codigo, cliente, quarto, quantidadeDiarias);

				// Preservar o valor original da reserva
				reserva.setValorTotal(valorTotal);

				reservas.add(reserva);
			}
		}

		return new DadosHotel(clientes, quartos, reservas);
	}

	// MÉTODOS AUXILIARES

	private static Cliente buscarCliente(ArrayList<Cliente> clientes, String cpf) {
		for (Cliente c : clientes) {
			if (c.getCpf().equals(cpf)) {
				return c;
			}
		}

		return null;
	}

	private static Quarto buscarQuarto(ArrayList<Quarto> quartos, int numero) {
		for (Quarto q : quartos) {
			if (q.getNumero() == numero) {
				return q;
			}
		}

		return null;
	}

	// CARREGAR DIRETAMENTE NO HOTEL
	public static void carregarNoHotel(Hotel hotel, String caminho) throws IOException {
		File arquivo = new File(caminho);
		
		if (!arquivo.exists()) {
	        System.out.println("Nenhum arquivo encontrado. Iniciando hotel vazio!");
	        return;
	    }
		
		DadosHotel dados = carregar(caminho);

		hotel.listarClientes().clear();
		hotel.listarQuartos().clear();
		hotel.listarReservas().clear();

		hotel.listarClientes().addAll(dados.getClientes());
		hotel.listarQuartos().addAll(dados.getQuartos());
		hotel.listarReservas().addAll(dados.getReservas());

	}
}
