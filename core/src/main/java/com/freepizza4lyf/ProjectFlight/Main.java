package com.freepizza4lyf.ProjectFlight;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.freepizza4lyf.ProjectFlight.entities.BasicFood;
import com.freepizza4lyf.ProjectFlight.entities.Player;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private Player player;
    private ShapeRenderer shapeRenderer;
    private BasicFood food;


    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        player = new Player(15, 15,new Vector2(50,50),new Vector2(0,0));
        food = new BasicFood(10, 10, new Vector2(20,40), new Vector2(0,0));
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta,food.getHitBox());
        food.update(delta,player.getHitBox());
        shapeRenderer.begin(ShapeType.Filled);
        shapeRenderer.setColor(Color.BROWN);
        player.render(shapeRenderer);
        food.render(shapeRenderer);
        shapeRenderer.end();
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
