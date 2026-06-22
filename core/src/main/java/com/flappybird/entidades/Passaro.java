package com.flappybird.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class Passaro extends Entidade {

    private float velocidadeY = 0;
    private float GRAVIDADE = -800f;
    private float FORCA_PULO = 400f;

    public Passaro(float x, float y) {
        super("sprites/Passaro.png", x, y, 160, 160);
    }

    public void update() {
        float delta = Gdx.graphics.getDeltaTime();

        // Aplica gravidade
        velocidadeY += GRAVIDADE * delta;
        rectangle.y += velocidadeY * delta;

        // Pula com espaço ou clique
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || Gdx.input.justTouched()) {
            velocidadeY = FORCA_PULO;
        }

        // Não deixa cair fora da tela
        if (rectangle.y < 0) {
            rectangle.y = 0;
            velocidadeY = 0;
        }
    }
}