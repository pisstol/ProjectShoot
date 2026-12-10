package com.freepizza4lyf.ProjectFlight.entities;

import java.util.Arrays;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class FoodHandler{

    protected BasicFood[] foodArray;

    public FoodHandler(BasicFood[] foodArray){
        this.foodArray = foodArray;
    }


    public void addFood (int amount){
        for (int i=0;i<amount;i++){
            BasicFood newFood = new BasicFood(10, 10, new Vector2(MathUtils.random(Gdx.graphics.getHeight()),MathUtils.random(Gdx.graphics.getWidth())), new Vector2(0, 0));
            foodArray[i] = newFood;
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
        for (int i=0;i<foodArray.length;i++){
            BasicFood food = foodArray[i];
            if(food.RectCollisionCheck(playerHitBox)){
                removeAt(i);
                player.GrowInSize();
            }
        }
    }

    public void removeAt(int index){
        if (index < 0 || index >= foodArray.length){
            return;
        }
        int last = foodArray.length -1;
        foodArray[index] = foodArray[last];
        foodArray = Arrays.copyOf(foodArray, last);
    }
}
