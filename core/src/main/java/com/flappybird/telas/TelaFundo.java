package com.flappybird.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TelaFundo {
    private Texture imagemFundoAtual;
    private Texture imagemFundoProximo;
    private Texture imagemDia;
    private Texture imagemNoite;
    private float xFundo, velocidade = 200;
    private boolean dia = true;
    private int ultimaTroca = 0;

    public TelaFundo() {
        imagemDia = new Texture(Gdx.files.internal("sprites/background-day.png"));
        imagemNoite = new Texture(Gdx.files.internal("sprites/background-night.png"));

        imagemFundoAtual = imagemDia;
        imagemFundoProximo = imagemDia;
        xFundo = 0;
    }

    // atualiza a imagem de fundo de acordo com a pontuacao
    public void atualizar(int pontuacao) {
        xFundo -= velocidade * Gdx.graphics.getDeltaTime();
        float larguraTela = Gdx.graphics.getWidth();

        if (pontuacao >= ultimaTroca + 10) {
            if (dia) {
                imagemFundoProximo = imagemNoite;
            } else {
                imagemFundoProximo = imagemDia;
            }
            dia = !dia;
            ultimaTroca = pontuacao;
        }

        if (xFundo <= -larguraTela) {
            xFundo = 0;
            imagemFundoAtual = imagemFundoProximo;
        }
    }

    public void draw(SpriteBatch batch) {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        batch.draw(imagemFundoAtual, xFundo, 0, larguraTela, alturaTela);
        batch.draw(imagemFundoProximo, xFundo + larguraTela, 0, larguraTela, alturaTela);
    }

    public void resetar() {
        imagemFundoAtual = imagemDia;
        imagemFundoProximo = imagemDia;
        xFundo = 0;
        dia = true;
        ultimaTroca = 0;
    }

    public void dispose() {
        this.imagemDia.dispose();
        this.imagemNoite.dispose();
    }
}
