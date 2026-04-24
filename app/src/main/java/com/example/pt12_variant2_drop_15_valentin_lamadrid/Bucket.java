package com.example.pt12_variant2_drop_15_valentin_lamadrid;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Bucket extends Actor {
    private Texture texture;

    public Bucket(Texture texture) {
        this.texture = texture;
        setSize(96, 96); // Increased from 64x64
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }
}
