package com.flappybird.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Chao {

    private Entidade chao1;
    private Entidade chao2;
    private float velocidade;

    public Chao(String imagem,
                float y,
                float largura,
                float altura,
                float velocidade) {

        this.velocidade = velocidade;

        float telaLargura = Gdx.graphics.getWidth();

        chao1 = new Entidade(imagem, 0, y, largura, altura);
        chao2 = new Entidade(imagem, telaLargura, y, largura, altura);

        chao1.definirHitboxColisao(0, 0, largura, 60);
        chao2.definirHitboxColisao(0, 0, largura, 60);
    }

    public void atualizar(float deltaTime) {

        float movimento = velocidade * deltaTime;

        chao1.mover(-movimento, 0);
        chao2.mover(-movimento, 0);

        float larguraTela = Gdx.graphics.getWidth();

        if (chao1.getX() <= -larguraTela) {
            chao1.setPosicao(
                chao2.getX() + larguraTela,
                chao1.getY()
            );
        }

        if (chao2.getX() <= -larguraTela) {
            chao2.setPosicao(
                chao1.getX() + larguraTela,
                chao2.getY()
            );
        }

    }

    public void draw(SpriteBatch batch) {
        chao1.draw(batch);
        chao2.draw(batch);
    }

    public void dispose() {
        chao1.dispose();
        chao2.dispose();
    }

    public Entidade getChao1() {
        return chao1;
    }

    public Entidade getChao2() {
        return chao2;
    }

    public boolean colidiuCom(Entidade alvo) {
    return chao1.colidiuCom(alvo) || chao2.colidiuCom(alvo);
}
}