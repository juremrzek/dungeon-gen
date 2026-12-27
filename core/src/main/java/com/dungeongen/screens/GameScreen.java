package com.dungeongen.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.dungeongen.DungeonGen;

/** Placeholder screen: draws a rectangle and some text. Replace with the actual game. */
public class GameScreen extends ScreenAdapter {
    private static final float WORLD_WIDTH = 1280;
    private static final float WORLD_HEIGHT = 720;

    private final DungeonGen game;
    private final Viewport viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT);

    public GameScreen(DungeonGen game) {
        this.game = game;
    }

    @Override
    public void render(float delta) {
        update(delta);
        draw();
    }

    private void update(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();

        game.shapes.setProjectionMatrix(viewport.getCamera().combined);
        game.shapes.begin(ShapeRenderer.ShapeType.Line);
        game.shapes.setColor(Color.GRAY);
        game.shapes.rect(WORLD_WIDTH / 2 - 200, WORLD_HEIGHT / 2 - 100, 400, 200);
        game.shapes.end();

        game.batch.setProjectionMatrix(viewport.getCamera().combined);
        game.batch.begin();
        game.font.draw(game.batch, "DungeonGen", WORLD_WIDTH / 2 - 45, WORLD_HEIGHT / 2 + 5);
        game.font.draw(game.batch, "FPS: " + Gdx.graphics.getFramesPerSecond() + "   Esc: quit", 20, WORLD_HEIGHT - 20);
        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }
}
