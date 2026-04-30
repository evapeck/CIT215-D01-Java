package io.github.gamedemo;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {

private Texture backgroundImage;
private Sprite background;
private Player dog;
private SpriteBatch batch;
private FitViewport viewport;
private Ball ball;

    @Override
    public void create() {
        // Prepare your application here.
         //dogImage = new Texture("dog.png");
         backgroundImage = new Texture("background-clouds.jpg");
         dog = new Player();
         ball = new Ball();
         background = new Sprite(backgroundImage);
         batch = new SpriteBatch();  
         
         viewport = new FitViewport(8, 5);  // 8x5 units
         dog.setSize(1, 1); // set in 1 unit block in 8x5 viewport
         dog.setPosition(1, 1); // default (0,0) bottom left!
         background.setSize(viewport.getWorldWidth(), viewport.getWorldHeight()); 
         background.setPosition(0, 0); // bottom left
    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;
        
        // Resize your application here. The parameters represent the new window size.
        viewport.update(width, height, true); // true centers the camera
    }

    @Override
    public void render() {
        // Draw your application here.
         ScreenUtils.clear(Color.BLACK); 
         viewport.apply();                
         batch.setProjectionMatrix(viewport.getCamera().combined); 
         batch.begin();
         background.draw(batch); // background first!
         dog.draw(batch);  
         ball.draw(batch);         
         batch.end();
         move();
         dog.input();
         ball.update(viewport);
         onCollision();
    }

    public void onCollision() {
        Rectangle dogHitbox = dog.getBoundingRectangle();
        Rectangle ballHitbox = ball.getBoundingRectangle();
        if (dogHitbox.overlaps(ballHitbox)) {
                    System.out.println("Collision");
                    float randomX = MathUtils.random(0, 
                    viewport.getWorldWidth() - ball.getWidth());
                    float randomY = MathUtils.random(0, 
                    viewport.getWorldHeight() - ball.getHeight());

                    // change ball color and position on collision, used Google to find random color code
                    Color randomColor = new Color(MathUtils.random(), MathUtils.random(), MathUtils.random(), 1);
                    ball.setColor(randomColor);
                    ball.setPosition(randomX, randomY);
        }
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }

    public void move() {
       // dog.translateX(1); // Move right but too fast
      //dog.translateX(1 * Gdx.graphics.getDeltaTime());
      dog.setX(MathUtils.clamp(dog.getX(), 
      0, viewport.getWorldWidth() - dog.getWidth()));
    }
}