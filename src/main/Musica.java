package main;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

import javazoom.jl.player.Player;

public class Musica {

	private volatile boolean tocando;
	private volatile Player player;
	private Thread thread;

	public void tocarEmLoop(String caminho) {
		parar();
		tocando = true;
		thread = new Thread(() -> {
			while (tocando) {
				try (BufferedInputStream entrada = new BufferedInputStream(new FileInputStream(caminho), 256 * 1024)) {
					Player atual = new Player(entrada);
					player = atual;
					if (!tocando) {
						atual.close();
						break;
					}
					atual.play();
				} catch (Exception e) {
					if (tocando) {
						System.out.println("Nao foi possivel tocar a musica: " + caminho);
						e.printStackTrace();
					}
					break;
				}
			}
		}, "musica-fase-1");
		thread.setDaemon(true);
		thread.start();
	}

	public void parar() {
		tocando = false;
		Player atual = player;
		player = null;
		if (atual != null) {
			atual.close();
		}
	}
}
