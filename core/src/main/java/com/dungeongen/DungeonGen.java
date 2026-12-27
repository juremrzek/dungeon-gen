package com.dungeongen;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.dungeongen.screens.GameScreen;

/** Entry point. Owns the rendering resources shared by all screens. */
public class DungeonGen extends Game {
    public SpriteBatch batch;
    public ShapeRenderer shapes;
    public BitmapFont font;

    @Override
    public void create() {
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        font = new BitmapFont(); // libGDX's built-in font
        setScreen(new GameScreen(this));
    }

    @Override
    public void dispose() {
        if (screen != null) {
            screen.dispose();
        }
        batch.dispose();
        shapes.dispose();
        font.dispose();
    }
}
