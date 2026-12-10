package com.freepizza4lyf.ProjectFlight.entities;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BasicFood extends Entity {

    protected boolean isVisible = true;

    public BasicFood(int height, int width, Vector2 position, Vector2 velocity){
        super(height,width,position, velocity);
    }

    public void update(float delta, Rectangle rect){
        super.update(delta);
        RectCollisionCheck(rect);
    }


    public boolean RectCollisionCheck(Rectangle rect){
        if (hitBox.overlaps(rect) && isVisible){
            isVisible = false;
            hitBox.setPosition(new Vector2(0,0));
            height = 0;
            width = 0;
            hitBox.setSize(height,width);
            hitBox.setPosition(0,0);
            return true;
        }
        if (!isVisible){
            return false;
        } else{
            return false;
        }
    }


}
