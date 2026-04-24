package com.example.pt12_variant2_drop_15_valentin_lamadrid;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.Iterator;

public class GameScreen implements Screen {
    final DropGame game;
    private Stage stage;
    private Bucket bucketActor;
    private Group raindropGroup;
    private long lastDropTime;
    private int score;
    private int lives;
    private Label scoreLabel;
    private Label livesLabel;

    private Sound dropSound;
    private Music rainMusic;
    private Texture backgroundTexture;

    public GameScreen(final DropGame game) {
        this.game = game;
        this.stage = new Stage(new FitViewport(480, 800));
        Gdx.input.setInputProcessor(stage);

        // Ninja Training Assets
        backgroundTexture = game.manager.get("background.png", Texture.class);
        Texture ninjaTexture = game.manager.get("bucket.png", Texture.class);
        
        bucketActor = new Bucket(ninjaTexture);
        bucketActor.setPosition(480 / 2 - bucketActor.getWidth() / 2, 20);
        stage.addActor(bucketActor);

        raindropGroup = new Group();
        stage.addActor(raindropGroup);

        score = 0;
        lives = 3;

        // Initialize Audio
        if (game.manager.isLoaded("drop.wav")) {
            dropSound = game.manager.get("drop.wav", Sound.class);
        }
        
        if (game.manager.isLoaded("rain.wav")) {
            rainMusic = game.manager.get("rain.wav", Music.class);
        } else if (game.manager.isLoaded("rain.mp3")) {
            rainMusic = game.manager.get("rain.mp3", Music.class);
        }

        if (rainMusic != null) {
            rainMusic.setLooping(true);
            rainMusic.play();
        }

        Label.LabelStyle style = new Label.LabelStyle();
        style.font = game.font;
        
        scoreLabel = new Label("Score: 0", style);
        scoreLabel.setFontScale(1.5f);
        scoreLabel.setPosition(20, 750);
        stage.addActor(scoreLabel);

        livesLabel = new Label("Lives: 3", style);
        livesLabel.setFontScale(1.5f);
        livesLabel.setPosition(350, 750);
        stage.addActor(livesLabel);

        spawnRaindrop();
    }

    private void spawnRaindrop() {
        Texture shurikenTexture = game.manager.get("drop.png", Texture.class);
        Raindrop raindrop = new Raindrop(shurikenTexture);
        raindrop.setPosition(MathUtils.random(0, 480 - raindrop.getWidth()), 800);
        raindropGroup.addActor(raindrop);
        lastDropTime = TimeUtils.nanoTime();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Draw Background
        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();
        game.batch.draw(backgroundTexture, 0, 0, 480, 800);
        game.batch.end();

        if (Gdx.input.isTouched()) {
            float stageX = stage.screenToStageCoordinates(new com.badlogic.gdx.math.Vector2(Gdx.input.getX(), Gdx.input.getY())).x;
            bucketActor.setX(stageX - bucketActor.getWidth() / 2);
        }

        if (bucketActor.getX() < 0) bucketActor.setX(0);
        if (bucketActor.getX() > 480 - bucketActor.getWidth()) bucketActor.setX(480 - bucketActor.getWidth());

        if (TimeUtils.nanoTime() - lastDropTime > 900000000) spawnRaindrop();

        Iterator<Actor> iter = raindropGroup.getChildren().iterator();
        while (iter.hasNext()) {
            Raindrop raindrop = (Raindrop) iter.next();
            if (raindrop.getY() + raindrop.getHeight() < 0) {
                score++;
                scoreLabel.setText("Score: " + score);
                iter.remove(); 
            } else if (checkCollision(raindrop, bucketActor)) {
                lives--;
                livesLabel.setText("Lives: " + lives);
                if (dropSound != null) dropSound.play();
                iter.remove();
                if (lives <= 0) {
                    game.setScreen(new GameOverScreen(game, score));
                }
            }
        }

        stage.act(delta);
        stage.draw();
    }

    private boolean checkCollision(Actor a, Actor b) {
        Rectangle rectA = new Rectangle(a.getX(), a.getY(), a.getWidth(), a.getHeight());
        Rectangle rectB = new Rectangle(b.getX(), b.getY(), b.getWidth(), b.getHeight());
        return rectA.overlaps(rectB);
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() { 
        stage.dispose(); 
        if (rainMusic != null) rainMusic.stop();
    }
}
