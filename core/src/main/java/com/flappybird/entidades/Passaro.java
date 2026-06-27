package com.flappybird.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;

public class Passaro extends Entidade {

    private float velocidadeY = 0;
    private float gravidade = -800f;
    private float forca_pulo = 400f;
    
    private Sound somPulo;

    public Passaro(float x, float y) {
        super("sprites/Passaro.png", x, y, 120, 120);

        definirHitboxColisao(
            23, 33, 65, 46
        );

        somPulo = Gdx.audio.newSound(Gdx.files.internal("pulo.mp3"));
    }

    public void pular() {
        float delta = Gdx.graphics.getDeltaTime();

        // Aplica gravidade
        velocidadeY += gravidade * delta;
        mover(0, velocidadeY * delta);

        // Pula com espaço ou clique
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || Gdx.input.justTouched()) {
            velocidadeY = forca_pulo;
            somPulo.play();
        }

        // Não deixa cair fora da tela
        if (getY() < 0) {
            setPosicao(getX(), 0);
            velocidadeY = 0;
        }
    }

    @Override
        public void dispose() {
            super.dispose();
            somPulo.dispose();
        }
}