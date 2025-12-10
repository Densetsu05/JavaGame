package com.densetsu.game.states;

import java.awt.Graphics2D;

import com.densetsu.game.GamePanel;
import com.densetsu.game.entity.Player;
import com.densetsu.game.graphics.Font;
import com.densetsu.game.graphics.Sprite;
import com.densetsu.game.util.KeyHandler;
import com.densetsu.game.util.MouseHandler;
import com.densetsu.game.util.Vector2f;

public class PlayState extends GameState {

    private Font font;
    private Player player;

    public PlayState(GameStateManager gsm) {
        super(gsm);
        font = new Font("font/font.png", 10, 10);
        player = new Player(new Sprite("entity/linkformatted.png"), new Vector2f(300, 300), 128);
    }

    public void update() {
        player.update();
    }

    public void input(MouseHandler mouse, KeyHandler key) {
        player.input(mouse, key);
    }

    public void render(Graphics2D g) {
        Sprite.drawArray(g, font, GamePanel.oldFrameCount + " FPS", new Vector2f(GamePanel.width - 192, 32), 32, 32, 24,
                0);
        player.render(g);
    }
}
