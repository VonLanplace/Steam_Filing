package view;

import java.io.IOException;
import java.util.Scanner;

import controller.SteamController;

public class Main {
	public static void main(String[] args) {
		boolean loop = true;
		Scanner input = new Scanner(System.in);
		while (loop) {
			int opc = inputInt(input, texMainMenu());
			switch (opc) {
			case 1:
				printGames(input);
				inputString(input, "Press Enter");
				break;
			case 2:
				makeGames(input);
				break;
			case 9:
				loop = false;
				break;
			default:
				System.out.println("Opcao invalida!");
				break;
			}
			clearScreen();
		}
		input.close();
	}

	public static String texMainMenu() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("\r\n|---------------------|");
		buffer.append("\r\n|      Main Menu      |");
		buffer.append("\r\n|---------------------|");
		buffer.append("\r\n| 1. Ler Arquivo      |");
		buffer.append("\r\n| 2. Escrever Arquivo |");
		buffer.append("\r\n| 9. Fechar Programa  |");
		buffer.append("\r\n|---------------------|");
		buffer.append("\r\n");
		buffer.append("\r\nOpcao: ");
		return buffer.toString();
	}

	public static int inputInt(Scanner input, String text) {
		boolean validInput = false;
		int opc = 0;
		while (!validInput) {
			System.out.print(text);
			String aux = input.nextLine();
			try {
				opc = Integer.parseInt(aux);
				validInput = true;
			} catch (NumberFormatException e) {
				opc = -1;
				System.out.println("Insira um número Inteiro!");
			}
		}
		return opc;
	}

	public static double inputDouble(Scanner input, String text) {
		boolean validInput = false;
		double opc = 0;
		while (!validInput) {
			System.out.print(text);
			String aux = input.nextLine();
			try {
				opc = Double.parseDouble(aux);
				validInput = true;
			} catch (NumberFormatException e) {
				opc = -1;
				System.out.println("Insira um número Inteiro!");
			}
		}
		return opc;
	}

	public static String inputString(Scanner input, String text) {
		System.out.print(text);
		return input.nextLine();
	}

	public static void printGames(Scanner input) {
		SteamController controller = new SteamController();
		int year = inputInt(input, "Insira o Ano de lançamento: ");
		System.out.print("Insira o mês: ");
		String month = input.nextLine();
		double avg = inputDouble(input, "Insira o valor esperado para a média: ");
		try {
			controller.PrintFile(year, month, avg);
		} catch (RuntimeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void makeGames(Scanner input) {
		SteamController controller = new SteamController();
		int year = inputInt(input, "Insira o Ano de lançamento: ");
		String month = inputString(input, "Insira o mês: ");
		String dirPath = inputString(input, "Insira o caminho do Diretório: ");
		String fileName = inputString(input, "Insira o nome do Arquivo: ");

		try {
			controller.makeFile(year, month, dirPath, fileName);
		} catch (RuntimeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void clearScreen() {
		try {
			final String os = System.getProperty("os.name").toLowerCase();

			if (os.contains("windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} else {
				// Linux, Unix, macOS
				System.out.print("\033[H\033[2J");
				System.out.flush();

			}
		} catch (final Exception e) {
			System.out.println("\n".repeat(50));
		}
	}
}
