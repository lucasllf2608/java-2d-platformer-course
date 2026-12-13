package Entidades;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import Mundo.Camera;
import main.Game;

public class Player extends Entity{


	public boolean right, left, up, down;
	public boolean isJump = false;
	public double speed = 1.0;
	public static double life = 100, maxLife = 100;

	public int direita=1, esquerda=0;
	public int direcaoAtual= direita;
	public int movimentacao=0;
	public int frames = 0, maxFrames = 5, index = 0, maxIndex = 3;

	public BufferedImage[] playerRight;
	public BufferedImage[] playerLeft;

	public int jumpFrames = 0;
	public int jumpHeight = 32;
	public boolean podePular = true;

	public Player(int x, int y, int width, int height, BufferedImage sprite) {
		super(x, y, width, height, sprite);

	playerRight = new BufferedImage[4];
	playerLeft = new BufferedImage[4];

	for(int i=0; i<4; i++) {
		playerRight[i] = Game.spritesheet.getSprite(32+(i*16), 0, 16, 16);
	}

	for(int i=0; i<4; i++) {
		playerLeft[i] = Game.spritesheet.getSprite(80-(i*16), 16, 16, 16);
	}


	}
	
	public void tick() {
		movimentacao=0;

		if(!colisao((int)x, (int)(y + 2)) && isJump == false){
			y+=2;
		}

		if(up && podePular && isJump == false && colisao((int)x, (int)(y + 2))){
			isJump = true;
			podePular = false;
			jumpFrames = 0;
		}
		if(!up){
			podePular = true;
		}

		if(isJump){
			if(jumpFrames < jumpHeight && !colisao((int)x, (int)(y - 2))){
				y -= 2;
				jumpFrames += 2;
			}else{
				isJump = false;
			}
		}

		if(right && !colisao((int)(x + speed), (int)y)) {
			x+=speed;
			movimentacao=1;
			direcaoAtual=direita;
		}
		if(left && !colisao((int)(x - speed), (int)y)) {
			x-=speed;
			movimentacao=1;
			direcaoAtual=esquerda;
		}

		/*	
		if(up) {
			y-=speed;	
			movimentacao=1;
		}	
		if(down) {
			y+=speed;
			movimentacao=1;
		}   */
		


			if(movimentacao==1){
				frames++;
				if(frames==maxFrames) {
					frames=0;
					index++;
					if(index>maxIndex) {
						index=0;
					}
				}
			}

			Camera.x = Camera.clamp(this.getX() - (Game.WIDTH / 2), 0, Game.mundo.WIDTH * 16 - Game.WIDTH);
			Camera.y = Camera.clamp(this.getY() - (Game.HEIGHT / 2), 0, Game.mundo.HEIGHT * 16 - Game.HEIGHT);
	}


	public boolean colisao(int nextx, int nexty){
		Rectangle player = new Rectangle(nextx + maskx, nexty + masky, maskw, maskh);
		for(int i=0; i<Game.entities.size(); i++){
			Entity tempEntity = Game.entities.get(i);
			if(tempEntity instanceof Solido){
				Rectangle solido = new Rectangle(tempEntity.getX(), tempEntity.getY(), tempEntity.getWidth(), tempEntity.getHeight());
				if(player.intersects(solido)){
					return true;
				}
			}
		}
 		return false;
	}


	public void render(Graphics g) {
		if(direcaoAtual==direita && movimentacao==1) {
           g.drawImage(playerRight[index], this.getX()-Camera.x, this.getY()-Camera.y, null);
		}

		if(direcaoAtual==direita && movimentacao==0) {
           g.drawImage(playerRight[0],this.getX()-Camera.x, this.getY()-Camera.y, null);
		}

		if(direcaoAtual==esquerda && movimentacao==1) {
			g.drawImage(playerLeft[index], this.getX()-Camera.x, this.getY()-Camera.y, null);
		}
		
		if(direcaoAtual==esquerda && movimentacao==0) {
			g.drawImage(playerLeft[0], this.getX()-Camera.x, this.getY()-Camera.y, null);
		}

	}

}
