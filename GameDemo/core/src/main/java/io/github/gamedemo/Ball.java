package io.github.gamedemo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Ball extends Sprite {
    private float speed = 1f; // can adjust

    public Ball() {
        super(new Texture("dogtoy.png"));
        setPosition(4, 3); // start in middle of 8x5 viewport
        setSize(.75f,.75f); // 1 unit block in 8x5 viewport
    }

     public void update(FitViewport v) {
     if (this.getY() < 0 || this.getY()  > v.getWorldHeight() - this.getHeight() ) 
               speed = -speed;  // reverse direction at 0 and worldHeight
     this.translateY(speed*Gdx.graphics.getDeltaTime()); 
    }
}
