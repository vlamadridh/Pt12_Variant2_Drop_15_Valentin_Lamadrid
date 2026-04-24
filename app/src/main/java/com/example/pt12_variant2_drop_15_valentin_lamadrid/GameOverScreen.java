package com.example.pt12_variant2_drop_15_valentin_lamadrid;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameOverScreen implements Screen {
    private final DropGame game;
    private Stage stage;
    private int score;

    public GameOverScreen(final DropGame game, int score) {
        this.game = game;
        this.score = score;
        // Portrait resolution: 480x800
        this.stage = new Stage(new FitViewport(480, 800));
        Gdx.input.setInputProcessor(stage);

        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = game.font;

        Label gameOverLabel = new Label("GAME OVER", labelStyle);
        gameOverLabel.setFontScale(3.0f);
        table.add(gameOverLabel).padBottom(40);
        table.row();

        Label scoreLabel = new Label("Final Score: " + score, labelStyle);
        scoreLabel.setFontScale(2.0f);
        table.add(scoreLabel).padBottom(80);
        table.row();

        Label retryLabel = new Label("Tap to Try Again", labelStyle);
        retryLabel.setFontScale(1.5f);
        table.add(retryLabel);

        stage.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new GameScreen(game));
            }
        });
    }

    @Override public void show() {}

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.5f, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
    }

    @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() { stage.dispose(); }
}
