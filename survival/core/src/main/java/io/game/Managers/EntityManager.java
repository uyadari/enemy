package io.game.Managers;

import io.game.Entities.Enemy;
import io.game.Entities.Entity;
import io.game.Entities.Player;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Circle;

import java.util.ArrayList;
import java.util.List;

public class EntityManager {
    private static EntityManager instance;
    private Player player;
    private List<Entity> entities;

    public EntityManager() {
        entities = new ArrayList<>();
    }

    public static EntityManager getInstance() {
        if (instance == null) instance = new EntityManager();
        return instance;
    }

    public void addEntity(Entity e) {
        entities.add(e);
    }

    public void addPlayer(Player p) {
        this.player = p;
        addEntity(p);
    }

    public Player getPlayer() {
        return player;
    }

    public void update() {
        Player attacker = getPlayer();

        for (Entity e : entities) {
            e.update();
        }

        boolean isAttacking = Gdx.input.isKeyJustPressed(Input.Keys.E);

        Circle attackZone = null;
        if (isAttacking && attacker != null) {
            attackZone = new Circle(attacker.getX() + attacker.getWidth() / 2, attacker.getY() + attacker.getHeight() / 2, attacker.getAttackRadius());
        }

        for (Entity e : entities) {
            for (Entity e2 : entities) {

                if (!e.equals(e2)) {

                    if (e.getSprite().getBoundingRectangle().overlaps(e2.getSprite().getBoundingRectangle())) {
                        e.onCollide();
                        e2.onCollide();
                    }

                    if (isAttacking && attackZone != null && e.equals(attacker) && e2 instanceof Enemy) {

                        com.badlogic.gdx.math.Rectangle attackRect = new com.badlogic.gdx.math.Rectangle(attackZone.x - attackZone.radius, attackZone.y - attackZone.radius, attackZone.radius * 2, attackZone.radius * 2);

                        com.badlogic.gdx.math.Rectangle targetRect = e2.getSprite().getBoundingRectangle();

                        if (attackRect.overlaps(targetRect)) {

                            System.out.println("Attack hit enemy!");
                            e2.takeDamage(attacker.getDamage());

                        }
                    }
                }
            }
        }
        int enemyCount = 0;
        entities.removeIf(Entity::isDestroyed);
        for (Entity e : entities) {
            if (e instanceof Enemy) {
                enemyCount++;
            }
        }
        if (enemyCount == 0) {
            System.out.println("Victory - all enemies defeated!");

            Gdx.app.exit();
        }
    }

    public void draw() {
        for (Entity e : entities) {
            if (e != null) {
                e.draw();
            }
        }
    }
}
