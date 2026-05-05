package io.github.DuckHuntGame;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {

private Texture backgroundImage;
private Sprite background;
private SpriteBatch batch;
private FitViewport viewport;
private ArrayList<Ducks> ducks;
private Player reticle;

    @Override
    public void create() {
         backgroundImage = new Texture("C:\\Users\\evalp\\Java\\DuckHuntGame\\assets\\DuckHuntPNGs\\duckhuntbackground.png");
         ducks = new ArrayList<>();
         for (int i = 0; i < 5; i++) {
             ducks.add(new Ducks(
                 (float)Math.random() * 8,
                 0
             ));
         }
         reticle = new Player(viewport, ducks);
         background = new Sprite(backgroundImage);
         batch = new SpriteBatch();  
         viewport = new FitViewport(8, 6);  // 8x5 unit
         background.setSize(viewport.getWorldWidth(), viewport.getWorldHeight()); 
         background.setPosition(0, 0); // bottom left
         Gdx.graphics.setSystemCursor(Cursor.SystemCursor.None);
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
         ScreenUtils.clear(Color.BLACK); 
         viewport.apply();                
         batch.setProjectionMatrix(viewport.getCamera().combined); 
         for (Ducks duck : ducks) {
             duck.update(viewport);
         }

         Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
         viewport.unproject(mouse);
         reticle.setCenter(mouse.x, mouse.y);
        
         batch.begin();
         background.draw(batch); // background first!  
         for (Ducks duck : ducks) {
             duck.draw(batch);
         }
         reticle.draw(batch); 
         batch.end();
         reticle.input();
    }


   /* public void onCollision() {
    Rectangle playerHitbox = player.getBoundingRectangle();
    Rectangle duck1Hitbox = duck1.getBoundingRectangle();
    Rectangle duck2Hitbox = duck2.getBoundingRectangle();
    if (playerHitbox.overlaps(duck1Hitbox) || playerHitbox.overlaps(duck2Hitbox)) {
                System.out.println("Collision");
                float randomX = MathUtils.random(0, 
                viewport.getWorldWidth() - duck1.getWidth());
                float randomY = MathUtils.random(0, 
                viewport.getWorldHeight() - duck1.getHeight());

                // change duck color and position on collision, used Google to find random color code
                duck1.setPosition(randomX, randomY);
        }
    } */

    @Override
    public void pause() {
        // Invoked when your application is paused.
        Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
        Gdx.graphics.setSystemCursor(Cursor.SystemCursor.None);
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }
}