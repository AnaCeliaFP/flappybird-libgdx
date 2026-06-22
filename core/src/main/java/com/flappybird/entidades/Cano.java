package com.flappybird.entidades;

public class Cano extends Entidade {

    private float velocidade;

    public Cano( String arquivoImagem,
                float x,
                float y,
                float largura,
                float altura,
                float velocidade) {

        super(arquivoImagem, x, y, largura, altura);
        this.velocidade = velocidade;
    
    }
    
    public void mover(float deltaTime) { //deltaTime = Gdx.graphics.getDeltaTime()
        rectangle.x -= velocidade * deltaTime;
    }

}