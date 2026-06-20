package com.flappybird.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TelaGameOver extends ApplicationAdapter{
    private SpriteBatch batch;
    private Texture imagemGameOver;
    private boolean terminouJogo = false;

    public TelaGameOver(SpriteBatch batch) {
        this.batch = batch;
        this.imagemGameOver = new Texture(Gdx.files.internal("sprites/gameover.png"));
    }

    protected void desenhar() {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        if(terminouJogo == true) {
            batch.draw(imagemGameOver, 0, 0, larguraTela, alturaTela);
        }
    }

    public void jogoTerminou() {
        terminouJogo = true;
    }
    
    @Override
    public void dispose() {
        batch.dispose();
        imagemGameOver.dispose(); 
    }
}
