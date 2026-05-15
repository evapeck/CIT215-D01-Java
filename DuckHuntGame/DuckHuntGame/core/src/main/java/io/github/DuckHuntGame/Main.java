package io.github.DuckHuntGame;

import java.util.ArrayList;
import java.util.Iterator;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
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
    private BitmapFont font;
    private int wave = 1;
    private float timer = 30f;
    private boolean gameOver = false;
    private ShapeRenderer shapeRenderer;

    @Override
    public void create() {
         viewport = new FitViewport(8, 6);  // 8x5 unit
         backgroundImage = new Texture("duckhuntbackground.png");
         background = new Sprite(backgroundImage);
         background.setSize(viewport.getWorldWidth(), viewport.getWorldHeight()); 
         background.setPosition(0, 0); // bottom left 
         ducks = new ArrayList<>();
         spawnWave(1);
         reticle = new Player(viewport, ducks);
         batch = new SpriteBatch();  
         font = new BitmapFont();
         shapeRenderer = new ShapeRenderer();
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
         float delta =  Gdx.graphics.getDeltaTime();
         ScreenUtils.clear(Color.BLACK); 
         viewport.apply();                
         batch.setProjectionMatrix(viewport.getCamera().combined); 
         Iterator<Ducks> iterator = ducks.iterator();
         while (iterator.hasNext()) {
             Ducks duck = iterator.next();
             duck.update(viewport);
             if (duck.shouldRemove()) {
                 iterator.remove();
            }
         }
         if (ducks.isEmpty() && !gameOver) {
             wave++;
             spawnWave(wave);
             timer = 30f; // Reset timer for next wave
         }
         // Update reticle position to follow mouse
         Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
         viewport.unproject(mouse);
         reticle.setCenter(mouse.x, mouse.y);
         reticle.input();
         if (!ducks.isEmpty()) {
            timer -= delta;
        }
        if (timer <= 0) {
            timer = 0;
            ducks.clear();
            gameOver = true;
        }
        if (gameOver && Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.SPACE)) {
            // Reset game state
            wave = 1;
            timer = 30f;
            gameOver = false;
            spawnWave(wave);
        }
         batch.begin();
         background.draw(batch); // background first!  
         for (Ducks duck : ducks) {
             duck.draw(batch);
         }
         reticle.draw(batch); 
         batch.end();
         batch.setProjectionMatrix( // Used chatgpt to eliminate blurry score text
         new Matrix4().setToOrtho2D(
            0,
            0,
            Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight()
                )
            );

        batch.begin();
        font.setColor(Color.WHITE);
        font.draw(batch,
            "Ducks Hit: " + reticle.getScore(),
            20,
            Gdx.graphics.getHeight() - 20);
        font.draw(batch,
            "Wave: " + wave,
            20,
            Gdx.graphics.getHeight() - 50);
        if (timer <= 10) {
            font.setColor(Color.RED);
        } else {
            font.setColor(Color.BLACK);
        }
        font.draw(batch,
            "Time Left: " + (int)timer,
            20,
            Gdx.graphics.getHeight() - 80);
        batch.end();
        if (gameOver) {
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(Color.WHITE);

            // x, y, width, height
            shapeRenderer.rect(220, 190, 200, 75);

            shapeRenderer.end();
            batch.begin();
            font.setColor(Color.RED);
            font.draw(batch, 
                "GAME OVER", 
                275,
                250);
            font.draw(batch,
                 "Press SPACE to restart",
                 245,
                 220);
            batch.end();
        }       
    }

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
        batch.dispose();
        font.dispose();
        backgroundImage.dispose();
        for (Ducks duck : ducks) {
            duck.dispose();
        }
        reticle.dispose();
    }
    public void spawnWave(int amount) {
        // Spawn a new wave of ducks, increase speed each wave
        float waveSpeed = 2.0f + (wave * 0.3f);    

        for (int i = 0; i < amount; i++) {

            ducks.add(new Ducks(
                (float)Math.random() * viewport.getWorldWidth(),
                0,
                waveSpeed
            ));
        }
    }


}