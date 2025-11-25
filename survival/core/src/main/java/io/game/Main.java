package io.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer; // Zde je import
import com.badlogic.gdx.utils.ScreenUtils;
import io.game.Entities.Enemy;
import io.game.Entities.Player;
import io.game.Managers.EntityManager;
import io.game.Managers.SpriteManager;
import io.game.Managers.TextureManager;

public class Main extends ApplicationAdapter {
    private SpriteManager sm;
    private EntityManager em;
    private TextureManager tm;

    private ShapeRenderer shapeRenderer;

    @Override
    public void create() {
        tm = new TextureManager();
        sm = SpriteManager.getInstance();
        em = EntityManager.getInstance();

        shapeRenderer = new ShapeRenderer();

        em.addPlayer(new Player(400, 400, 10, 100, 10, "player"));
        em.addEntity(new Enemy(200, 200, 7, 100, 10, "enemy"));
        tm.loadTextures();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        em.update();
        sm.begin();
        em.draw();
        sm.end();
    }
    @Override
    public void dispose() {
        sm.dispose();
        shapeRenderer.dispose();
    }
}
