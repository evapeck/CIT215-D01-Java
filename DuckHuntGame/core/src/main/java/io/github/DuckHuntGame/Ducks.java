package io.github.DuckHuntGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Ducks extends Sprite {
        private float speed = 1f; // can adjust
        private float velocityX = 0f; // velocity is speed + direction
        private float velocityY = 0f; // velocity is speed + direction
        //private float delta = 0f; // time between frames
        private Texture aliveDuck;
        private Texture hitDuck;
        private boolean isHit = false;

    public Ducks(float x, float y) {
        super(new Texture("C:\\Users\\evalp\\Java\\DuckHuntGame\\assets\\DuckHuntPNGs\\flyingduckred.png"));
        aliveDuck = getTexture();
        hitDuck = new Texture("C:\\Users\\evalp\\Java\\DuckHuntGame\\assets\\DuckHuntPNGs\\duckhit.png");

        setSize(.75f, .75f);
        setPosition(x, y);

        velocityX = (float)(Math.random() * 2 - 1) * speed;
        velocityY = (float)(Math.random() * 2 - 1) * speed;
        setFlip(velocityX < 0, false); // Flip horizontally based on direction
    }

     public void update(FitViewport v) {

        float delta =  Gdx.graphics.getDeltaTime(); // time between frames
        
        translateX(velocityX * delta);
        translateY(velocityY * delta);
        
       if (this.getY() < 0 || this.getY()  > v.getWorldHeight() - this.getHeight() ) 
             velocityY = -velocityY;  // reverse direction at 0 and worldHeight

       
        if (this.getX() < 0 || this.getX() > v.getWorldWidth() - this.getWidth()) {
             velocityX = -velocityX;  // reverse direction at 0 and worldWidth
             setX(Math.max(0, Math.min(getX(), v.getWorldWidth() - getWidth()))); // keep within horizontal bounds
             this.setFlip(velocityX < 0, false); // Flip horizontally based on direction
        }
    }

    public void hit() {
        isHit = true;
        setTexture(hitDuck);
    }

}
