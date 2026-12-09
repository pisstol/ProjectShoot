package com.freepizza4lyf.ProjectFlight.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Vector2;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Player extends Entity{

    protected float moveSpeed = 200f;

    public Player(int height, int width, Vector2 position, Vector2 velocity){
        super(height,width,position, velocity);
    }

    @Override
    public void update(float delta){
        super.update(delta);
        handleInput();
    }

    public void handleInput(){
        velocity.set(0,0);

        if(Gdx.input.isKeyPressed(Keys.W)){
            velocity.y += 1;
        }
        if(Gdx.input.isKeyPressed(Keys.S)){
            velocity.y -= 1;
        }
        if(Gdx.input.isKeyPressed(Keys.A)){
            velocity.x -= 1;
        }
        if(Gdx.input.isKeyPressed(Keys.D)){
            velocity.x += 1;
        }
        if(velocity.len2() > 0){
            velocity.nor().scl(moveSpeed);
        }
    }
}
