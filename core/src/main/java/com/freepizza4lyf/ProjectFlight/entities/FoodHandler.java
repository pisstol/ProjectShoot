package com.freepizza4lyf.ProjectFlight.entities;



import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class FoodHandler{

    protected Array<BasicFood> foodArray = new Array<>();

    public FoodHandler(Array<BasicFood> foodArray){
        this.foodArray = foodArray;
    }


    public void addFood (int amount){
        for (int i=0;i<amount;i++){
            BasicFood newFood = new BasicFood(10, 10, new Vector2(MathUtils.random(Gdx.graphics.getWidth() - 10f - 60f),MathUtils.random(Gdx.graphics.getHeight() - 10f)), new Vector2(0, 0));
            foodArray.add(newFood);
        }
    }

    public void render(ShapeRenderer shapeRenderer){
        shapeRenderer.setColor(Color.RED);
        for(BasicFood food : foodArray) {
            if (food != null){
                shapeRenderer.rect(food.getPosition().x, food.getPosition().y, food.getWidth(), food.getHeight());
            }
        }
    }

    public void update(Player player){
        Rectangle playerHitBox = player.getHitBox();
        for (int i=0;i<foodArray.size;i++){
            BasicFood food = foodArray.get(i);
            if(food.RectCollisionCheck(playerHitBox)){
                player.GrowInSize();
                foodArray.removeValue(food, true);
            }
        }
        if (foodArray.size == 0){
            int playerScore = player.getScore();
            if (playerScore > 0){
                if (playerScore * 2 > 100){
                    addFood(50);
                }
                else{
                    addFood(playerScore * 2);
                }
            }
            else{
                addFood(15);
            }
        }
    }
}
