package com.flappybird.entidades;

import com.badlogic.gdx.Gdx;

public class Chao extends Entidade{
    private float velocidade;

    public Chao(float x, float y) {
        super("sprites/base.png", x, y, Gdx.graphics.getWidth(), 500);
        definirHitboxColisao(0, 0, Gdx.graphics.getWidth(), 60);
        this.velocidade = 200;
    }

    public void atualizar(float deltaTime) {
        float movimento = velocidade * deltaTime;

        mover(-movimento, 0);

        float larguraTela = getLargura();
        
        if (getX() <= -larguraTela) {
            setPosicao(getX() + larguraTela * 2, getY());
        }
    }
}