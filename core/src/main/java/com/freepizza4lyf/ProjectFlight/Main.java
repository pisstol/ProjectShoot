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
import com.freepizza4lyf.ProjectFlight.entities.FoodHandler;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private Player player;
    private ShapeRenderer shapeRenderer;
    private FoodHandler foodHandler;
    private int foodAmount = 30;
    private BasicFood[] onScreenFood = new BasicFood[foodAmount];


    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        player = new Player(15, 15,new Vector2(50,50),new Vector2(0,0));
        foodHandler = new FoodHandler(onScreenFood);
        foodHandler.addFood(foodAmount);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        foodHandler.update(player);
        shapeRenderer.begin(ShapeType.Filled);
        shapeRenderer.setColor(Color.BROWN);
        player.render(shapeRenderer);
        foodHandler.render(shapeRenderer);
        shapeRenderer.end();
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
