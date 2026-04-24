package com.example.pt12_variant2_drop_15_valentin_lamadrid;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Raindrop extends Actor {
    private Texture texture;

    public Raindrop(Texture texture) {
        this.texture = texture;
        setSize(80, 80); // Increased from 64x64
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        setY(getY() - 200 * delta);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }
}
