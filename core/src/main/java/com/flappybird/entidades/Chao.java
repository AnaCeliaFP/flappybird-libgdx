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
    }

    public void atualizar(float deltaTime) {

        float movimento = velocidade * deltaTime;

        chao1.getRectangle().x -= movimento;
        chao2.getRectangle().x -= movimento;

        float larguraTela = Gdx.graphics.getWidth();

        // se saiu totalmente da tela, reposiciona no final da outra
        if (chao1.getX() <= -larguraTela) {
            chao1.getRectangle().x = chao2.getX() + larguraTela;
        }

        if (chao2.getX() <= -larguraTela) {
            chao2.getRectangle().x = chao1.getX() + larguraTela;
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