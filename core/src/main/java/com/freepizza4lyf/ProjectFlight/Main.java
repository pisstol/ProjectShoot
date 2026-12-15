package com.freepizza4lyf.ProjectFlight;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Array;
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
    private Array<BasicFood> onScreenFood = new Array<>();
    private SpriteBatch batch;
    private BitmapFont font;


    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        player = new Player(15, 15,new Vector2(50,50),new Vector2(0,0));
        foodHandler = new FoodHandler(onScreenFood);
        foodHandler.addFood(foodAmount);
        batch = new SpriteBatch();
        font = new BitmapFont(Gdx.files.internal("ohmanly_64.fnt"));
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

        batch.getProjectionMatrix().setToOrtho2D(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.begin();
        font.draw(batch, "Score:" + player.getScore(), 20f, Gdx.graphics.getHeight() - 20f);
        if (player.getScore() >= 100){
            font.draw(batch, "Game Over!",0, Gdx.graphics.getHeight()/2, Gdx.graphics.getWidth(),Align.center,false);
            onScreenFood.clear();
        }
        batch.end();

    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
        font.dispose();
        batch.dispose();
    }
}
