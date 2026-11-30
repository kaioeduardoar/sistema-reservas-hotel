import java.io.IOException;
import java.util.Scanner;

import service.Hotel;
import service.SaveAndLoad;
import ui.MenuCliente;
import ui.MenuQuarto;
import ui.MenuReserva;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Hotel hotel = new Hotel();
		carregar(hotel);

		MenuCliente serviceCliente = new MenuCliente(hotel, sc);
		MenuQuarto serviceQuarto = new MenuQuarto(hotel, sc);
		MenuReserva serviceReserva = new MenuReserva(hotel, sc);

		String escolha;
		do {
			escolha = menuPrincipal(sc);

			switch (escolha) {
			case "1":
				serviceCliente.init();
				break;
			case "2":
				serviceQuarto.init();
				break;
			case "3":
				serviceReserva.init();
				break;
			case "0":
				salvar(hotel);
				break;
			}

		} while (!escolha.equals("0"));
		
		System.out.println("Fim do programa.");
		sc.close();

	}

	static public String menuPrincipal(Scanner sc) {
		String escolha;
		System.out.println("\n".repeat(10));
		System.out.println("============================");
		System.out.println("      SISTEMA DE HOTEL      ");
		System.out.println("============================");

		System.out.println();
		System.out.println("1 - Opções de cliente");
		System.out.println("2 - Opções de quartos");
		System.out.println("3 - Opções de reservas");
		System.out.println();

		System.out.println("0 - Salvar e Sair");
		System.out.println("============================");

		System.out.print("Digite uma opção: ");
		escolha = sc.next();

		return escolha;
	}

	static public void salvar(Hotel hotel) {
		try {
			SaveAndLoad.salvar("dados_hotel.txt", hotel.listarClientes(), hotel.listarQuartos(),
					hotel.listarReservas());

			System.out.println("Dados salvos!");

		} catch (IOException e) {
			System.out.println("Erro ao salvar os dados!");
		}
	}

	static public void carregar(Hotel hotel) {
		try {
			SaveAndLoad.carregarNoHotel(hotel, "dados_hotel.txt");

			System.out.println("Dados carregados!");

		} catch (IOException e) {
			System.out.println("Não foi possível carregar os dados!");
		}
	}
}
