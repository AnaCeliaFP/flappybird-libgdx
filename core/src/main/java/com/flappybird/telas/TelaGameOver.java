package com.flappybird.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class TelaGameOver{
    private SpriteBatch batch;
    private Texture imagemGameOver;
    private Rectangle botaoPlay;
    private boolean reiniciar = false;
    private boolean terminouJogo = false;

    private Sound somGameOver;

    public TelaGameOver(SpriteBatch batch) {
        this.batch = batch;
        this.imagemGameOver = new Texture(Gdx.files.internal("sprites/gameover.png"));
        
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        somGameOver = Gdx.audio.newSound(Gdx.files.internal("audio/gameover.mp3"));

        float largura = larguraTela * 0.10f;
        float altura = alturaTela * 0.12f;
        float x = larguraTela * 0.45f;
        float y = alturaTela * 0.19f;

        botaoPlay = new Rectangle(x, y, largura, altura);
    }

    public void draw(SpriteBatch batch) {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        if (terminouJogo) {
            batch.draw(imagemGameOver, 0, 0, larguraTela, alturaTela);
            boolean jogadorClicou = Gdx.input.justTouched();

            if (jogadorClicou) {
                float posicaoCliqueX = Gdx.input.getX();
                float posicaoCliqueY = alturaTela - Gdx.input.getY();

                boolean clicouNoBotao = botaoPlay.contains(posicaoCliqueX, posicaoCliqueY);

                if (clicouNoBotao) {
                    reiniciar = true;
                }
            }
        }
    }

    public void jogoTerminou() {
        terminouJogo = true;
        somGameOver.play();
    }
    
    public boolean deveReiniciar(){
        return reiniciar;
    }

    public void resetar() {
        terminouJogo = false;
        reiniciar = false;
    }

    public void dispose() {
        batch.dispose();
        imagemGameOver.dispose(); 
        somGameOver.dispose();
    }
}
