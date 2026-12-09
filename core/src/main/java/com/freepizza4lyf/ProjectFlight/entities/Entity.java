package com.freepizza4lyf.ProjectFlight.entities;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Entity {
    protected int height = 0;
    protected int width = 0;
    protected Vector2 position = new Vector2(0,0);
    protected Vector2 velocity = new Vector2(0,0);
    protected Rectangle hitBox;

    public Entity(int height, int width, Vector2 position, Vector2 velocity){
        this.height = height;
        this.width = width;
        this.position = position;
        this.velocity = velocity;
        this.hitBox = new Rectangle(position.x, position.y, width, height);
    }

    public void update(float delta){
        position.mulAdd(velocity, delta);
        hitBox.setPosition(position.x, position.y);
    }

    public void render(ShapeRenderer shapeRenderer){
        shapeRenderer.rect(hitBox.x,hitBox.y,height,width);
    }

}
