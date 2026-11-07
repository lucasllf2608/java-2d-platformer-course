package main;

import java.awt.Color;
import java.awt.Graphics;

public class UserInterface {

	public void render(Graphics g) {
		g.setColor(Color.BLACK);
		g.fillRect(19, 14, 52, 7);

		g.setColor(Color.RED);
		g.fillRect(20, 15, 50, 5);

		g.setColor(Color.GREEN);
		g.fillRect(20, 15, (int) ((Game.player.life / Game.player.maxLife) * 50), 5);
	}

}
