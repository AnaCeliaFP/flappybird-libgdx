package com.flappybird.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TelaMenu extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture imagemMessage;
    private float deslocamentoY = 0;
    private int direcao = 1;
    private float velocidade = 40;
    private boolean comecouJogo = false;

    public TelaMenu(SpriteBatch batch) {
        this.batch = batch;
        this.imagemMessage = new Texture(Gdx.files.internal("sprites/message.png"));
    }

    protected void desenhar() {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        // Atualiza o deslocamento vertical da imagem
        deslocamentoY += direcao * velocidade * Gdx.graphics.getDeltaTime();
        if (deslocamentoY >= 20) {
            direcao = -1;
        }

        if (deslocamentoY <= -20) {
            direcao = 1;
        }

        //verifica se o jogo começou para desenhar a mensagem de início
        if(Gdx.input.justTouched()) {
            comecouJogo = true;
        }

        if(comecouJogo == false) {
            batch.draw(imagemMessage, 0, deslocamentoY, larguraTela, alturaTela);
        }
        
    }

    public boolean jogoComecou() {
        return comecouJogo;
    }

    @Override
    public void dispose() {
        batch.dispose();
        imagemMessage.dispose(); 
    }
}
