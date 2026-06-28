package com.flappybird.entidades;

public class Cano extends Entidade {

    private float velocidade;

    public Cano(String arquivoImagem,
            float x,
            float y,
            float largura,
            float altura,
            float velocidade) {

        super(arquivoImagem, x, y, largura, altura);
        this.velocidade = velocidade;

        definirHitboxColisao(largura * 0.475f, 170, largura * 0.05f, altura - 340);

    }

    @Override
    public void atualizar(float dt) {
        mover(-velocidade * dt, 0);
    }

}