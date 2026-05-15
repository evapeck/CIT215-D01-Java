package io.github.DuckHuntGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Ducks extends Sprite {
        private float speed;
        private float velocityX = 0f; // velocity is speed + direction
        private float velocityY = 0f; // velocity is speed + direction
        private Texture aliveDuck;
        private Texture hitDuck;
        private boolean isHit = false;
        private float deadTimer = 0f; // time since hit, for removing duck after falling
        private float deadDuration = 1.0f;
        private boolean remove = false;
        private float minSpeed = 0.5f;
        private Sound quackSound;

    public Ducks(float x, float y, float speed) {
        super(new Texture(Gdx.files.internal("flyingduckred.png")));
        this.speed = speed;
        aliveDuck = getTexture();
        hitDuck = new Texture(Gdx.files.internal("duckhit.png"));
        quackSound = Gdx.audio.newSound(Gdx.files.internal("duckquack.mp3"));

        setSize(.75f, .75f);
        setPosition(x, y);
        
        // consulted chatgpt to randomize and normalize velocity so ducks are not super slow
        float dx = (float)(Math.random() * 2 - 1);
        float dy = (float)(Math.random() * 2 - 1);

        float length = (float)Math.sqrt(dx * dx + dy * dy);
        if (length == 0) {
            dx = 1;
            dy = 0;
            length = 1;
        }

        dx /= length;
        dy /= length;

        float finalSpeed = minSpeed + (float)Math.random() * (speed - minSpeed);

        velocityX = dx * finalSpeed;
        velocityY = dy * finalSpeed;
        setFlip(velocityX < 0, false); // Flip horizontally based on direction
    }

     public void update(FitViewport v) {

        float delta =  Gdx.graphics.getDeltaTime(); // time between frames
        
       if (!isHit) {

         translateX(velocityX * delta);
         translateY(velocityY * delta);

       if (this.getY() <= 0 || this.getY()  > v.getWorldHeight() - this.getHeight() ) 
             velocityY = -velocityY;  // reverse direction at 0 and worldHeight
            setY(Math.max(0,
            Math.min(getY(), v.getWorldHeight() - getHeight())));

       
        if (this.getX() <= 0 || this.getX() > v.getWorldWidth() - this.getWidth()) {
             velocityX = -velocityX;  // reverse direction at 0 and worldWidth
             setX(Math.max(0, Math.min(getX(), v.getWorldWidth() - getWidth()))); // keep within horizontal bounds
             this.setFlip(velocityX < 0, false); // Flip horizontally based on direction
        }
       } 
       else {
           translateY(-2f * delta); // Fall down when hit
           deadTimer += delta;

           if (deadTimer >= deadDuration) {
               remove = true; // Mark for removal after falling for a certain time
           }
       }

       setBounds(getX(), getY(), getWidth(), getHeight());
    }

    public void hit() {

        if (!isHit) {
        isHit = true;
        quackSound.play();
        setTexture(hitDuck);
        velocityX = 0;
        velocityY = 0;
        }
    }

    public boolean shouldRemove() {
        return remove;
    }

    public void dispose() {
        aliveDuck.dispose();
        hitDuck.dispose();
    }
}
