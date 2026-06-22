package com.flappybird.entidades;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Entidade {
    protected Texture imagem; //Guarda a imagem
    protected Rectangle rectangle; //x, y, largura e altura

    public Entidade(String arquivoImagem, float x, float y, float largura, float altura) {
       
        imagem = new Texture(arquivoImagem);

        rectangle = new Rectangle();
        rectangle.x = x;
        rectangle.y = y;
        rectangle.width = largura;
        rectangle.height = altura;

    }

    public void draw(SpriteBatch batch) {
        batch.draw(imagem, rectangle.x, rectangle.y, rectangle.width, rectangle.height);      
    } 

    public boolean colidiuCom(Entidade outra) {
        return this.rectangle.overlaps(outra.getRectangle());
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void dispose() {
        imagem.dispose();
    }

    public float getX() {
        return rectangle.x;
    }
}
