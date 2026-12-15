package com.freepizza4lyf.ProjectFlight.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Player extends Entity{

    protected float moveSpeed = 200f;
    protected int score = 0;

    public Player(int height, int width, Vector2 position, Vector2 velocity){
        super(height,width,position, velocity);
    }

    //@Override
    public void update(float delta){
        super.update(delta);
        handleInput(delta);
        position.x = MathUtils.clamp(position.x,0f,Gdx.graphics.getWidth() - width);
        position.y = MathUtils.clamp(position.y, 0f, Gdx.graphics.getHeight() - height);
        hitBox.setPosition(position);
    }

    public void handleInput(float delta){
        velocity.set(0,0);

        if(Gdx.input.isKeyPressed(Keys.W)){
            velocity.y += 1 * delta;
        }
        if(Gdx.input.isKeyPressed(Keys.S)){
            velocity.y -= 1 * delta;
        }
        if(Gdx.input.isKeyPressed(Keys.A)){
            velocity.x -= 1 * delta;
        }
        if(Gdx.input.isKeyPressed(Keys.D)){
            velocity.x += 1 * delta;
        }
        if(velocity.len2() > 0){
            velocity.nor().scl(moveSpeed);
        }
    }

    public boolean RectCollisionCheck(Rectangle rect){
        if (hitBox.overlaps(rect)){
            GrowInSize();
            return true;
        }
        return false;
    }

    public void GrowInSize(){
        score += 1;
        height += 5;
        width += 5;
        moveSpeed += 10;
        hitBox.setSize(height,width);
    }
}
