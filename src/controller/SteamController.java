package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;

import model.Game;

public class SteamController {
	public SteamController() {
		super();
	}

	public ArrayList<Game> readFile(int year, String month, double avg) throws RuntimeException, IOException {

		// Opening directory location;
		String filename = "Steam Charts.csv";
		String newDir = System.getProperty("user.home") + "/temp";
		File folder = new File(newDir);
		if (!folder.exists())
			folder.mkdir();
		// Opening the file on Java
		File file = new File(newDir, filename);

		if (!file.exists())
			throw new FileNotFoundException("Arquivo " + filename + " não encontrado na pasta " + newDir);

		try {
			ArrayList<Game> lista = new ArrayList<Game>();
			FileInputStream fileInputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			String line = bufferedReader.readLine();
			line = bufferedReader.readLine();
			while (line != null) {
				Game game = new Game(line);
				if (game.getYear() == year && game.getMonth().equals(month)) {
					if (game.getAvg() >= avg) {
						lista.add(game);
					}
				}

				line = bufferedReader.readLine();
			}
			fileInputStream.close();
			inputStreamReader.close();
			bufferedReader.close();
			return lista;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}
	}

	private String formatedOut(ArrayList<Game> lista) {
		StringBuffer buffer = new StringBuffer();
		for (Game game : lista) {
			buffer.append("(");
			buffer.append(game.getGamename());
			buffer.append(" | ");
			buffer.append(game.getAvg());
			buffer.append(")");
			buffer.append("\r\n");
		}

		return buffer.toString();
	}

	public void PrintFile(int year, String month, double avg) throws RuntimeException, IOException {
		try {
			ArrayList<Game> list = readFile(year, month, avg);
			System.out.println(formatedOut(list));
		} catch (RuntimeException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}
	}

	public ArrayList<Game> readFile(int year, String month) throws RuntimeException, IOException {

		// Opening directory location;
		String filename = "Steam Charts.csv";
		String newDir = System.getProperty("user.home") + "/temp";
		File folder = new File(newDir);
		if (!folder.exists())
			folder.mkdir();
		// Opening the file on Java
		File file = new File(newDir, filename);

		if (!file.exists())
			throw new FileNotFoundException("Arquivo " + filename + " não encontrado na pasta " + newDir);

		try {
			ArrayList<Game> lista = new ArrayList<Game>();
			FileInputStream fileInputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			String line = bufferedReader.readLine();
			line = bufferedReader.readLine();
			while (line != null) {
				Game game = new Game(line);
				if (game.getYear() == year && game.getMonth().equals(month)) {
					lista.add(game);
				}

				line = bufferedReader.readLine();
			}
			fileInputStream.close();
			inputStreamReader.close();
			bufferedReader.close();
			return lista;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}
	}

	public void makeFile(int year, String month, String dirPath, String fileName) throws RuntimeException, IOException {
		try {
			ArrayList<Game> lista = readFile(year, month);
			fileName += ".csv";

			File diretorio = new File(dirPath);
			if (!diretorio.exists())
				diretorio.mkdir();

			File file = new File(diretorio, fileName);
			if (!file.exists())
				file.createNewFile();

			FileWriter fileWriter = new FileWriter(file);
			PrintWriter printWriter = new PrintWriter(fileWriter);

			for (Game game : lista) {
				printWriter.print(game.getGamename());
				printWriter.print(";");
				printWriter.print(game.getAvg());
				printWriter.print("\r\n");
			}

			printWriter.close();
			fileWriter.close();
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}
	}

}
