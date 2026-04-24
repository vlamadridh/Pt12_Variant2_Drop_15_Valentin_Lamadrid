package com.example.pt12_variant2_drop_15_valentin_lamadrid;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreetypeFontLoader;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class SplashScreen implements Screen {
    private final DropGame game;
    private Stage stage;
    private float displayTime = 3.0f;

    public SplashScreen(DropGame game) {
        this.game = game;
        this.stage = new Stage(new FitViewport(480, 800));
    }

    @Override
    public void show() {
        // Load Ninja Training assets
        game.manager.load("drop.png", Texture.class);
        game.manager.load("bucket.png", Texture.class);
        game.manager.load("background.png", Texture.class);
        
        // Load Sounds
        if (Gdx.files.internal("drop.wav").exists()) {
            game.manager.load("drop.wav", Sound.class);
        }
        // Support both wav and mp3 just in case
        if (Gdx.files.internal("rain.wav").exists()) {
            game.manager.load("rain.wav", Music.class);
        } else if (Gdx.files.internal("rain.mp3").exists()) {
            game.manager.load("rain.mp3", Music.class);
        }
        
        if (Gdx.files.internal("font.ttf").exists()) {
            FreetypeFontLoader.FreeTypeFontLoaderParameter params = new FreetypeFontLoader.FreeTypeFontLoaderParameter();
            params.fontFileName = "font.ttf";
            params.fontParameters.size = 48;
            game.manager.load("font.ttf", BitmapFont.class, params);
        }
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        displayTime -= delta;
        boolean loaded = game.manager.update();

        if (loaded && displayTime <= 0) {
            if (game.manager.isLoaded("font.ttf")) {
                game.font = game.manager.get("font.ttf", BitmapFont.class);
            }
            game.setScreen(new MainMenuScreen(game));
        }

        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();
        String text = "NINJA TRAINING...";
        game.font.getData().setScale(1.5f);
        game.font.draw(game.batch, text, 480/2f - 120, 800/2f);
        game.batch.end();

        stage.act();
        stage.draw();
    }

    @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() { stage.dispose(); }
}
