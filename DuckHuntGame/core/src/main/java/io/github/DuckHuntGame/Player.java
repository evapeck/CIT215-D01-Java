package io.github.DuckHuntGame;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.Viewport;


public class Player extends Sprite {

    private Viewport viewport;
    private ArrayList<Ducks> ducks;

    public Player(Viewport viewport, ArrayList<Ducks> ducks) {
        super(new Texture("C:\\Users\\evalp\\Java\\DuckHuntGame\\assets\\DuckHuntPNGs\\reticle.png")); // Load your player texture here
        this.viewport = viewport;
        this.ducks = ducks;
        // set cursor as reticle image
        Pixmap pixmap = new Pixmap(Gdx.files.internal("C:\\Users\\evalp\\Java\\DuckHuntGame\\assets\\DuckHuntPNGs\\reticle.png"));
        // Set hotspot to the middle of it (0,0 would be the top-left corner)
        int xHotspot = pixmap.getWidth() / 2;
        int yHotspot = pixmap.getHeight() / 2;
        Cursor cursor = Gdx.graphics.newCursor(pixmap, xHotspot, yHotspot);
        Gdx.graphics.setCursor(cursor);
        pixmap.dispose();
        setSize(0.75f, 0.75f); // Set size in world units (adjust as needed) */
    }

    public void input() {
        // Handle player input here (e.g., shooting)
        if (Gdx.input.justTouched()) {
            // Check for hits on ducks, etc.
            handleShot();
        }
    }

    public void handleShot() {
    if (ducks == null || viewport == null) return;
    Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
    viewport.unproject(mouse);

    for (Ducks duck : ducks) {
        if (duck.getBoundingRectangle().contains(mouse.x, mouse.y)) {
            duck.hit();
        }
    }
}
}
