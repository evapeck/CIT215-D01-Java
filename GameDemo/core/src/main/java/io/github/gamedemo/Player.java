package io.github.gamedemo;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Player extends Sprite {
    
    //private String image = "dog.png";
    private float speed = 2f; // can adjust 
    private float velocityY = 0f; // velocity is speed + direction
    private final float gravity = -9.8f; // Adjust as needed
    private final float jumpVelocity = 5f; //  Adjust as needed
    private boolean isGrounded = true;

    public Player() {
        super(new Texture("dog.png"));
    }
    
        public void input() {
       
        float delta = Gdx.graphics.getDeltaTime(); // for all hw frame rate
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            this.translateX(-speed*delta); // Move left
            this.setFlip(true, false); // Flip horizontally when moving left
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            this.translateX(speed*delta); // Move right
            this.setFlip(false, false); // Normal orientation when moving right
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && isGrounded) {
            velocityY = jumpVelocity;
            isGrounded = false;
        }

        // Come down with gravity
        velocityY += gravity * delta;
        this.translateY(velocityY * delta);
        // Check if you reached the ground at 1
        if (this.getY() <= 1) {
            this.setY(1);
            velocityY = 0;
            isGrounded = true;
        }
    }  
}
