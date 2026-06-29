package com.flappybird.entidades;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;


public abstract class Entidade {
    protected Texture imagem; //Guarda a imagem
    protected Rectangle rectangle; //x, y, largura e altura

    protected Rectangle colisao; // hitbox de colisão
    private float offsetX, offsetY; // offset da hitbox de colisão

    public Entidade(String arquivoImagem, float x, float y, float largura, float altura) {

        imagem = new Texture(arquivoImagem);

        rectangle = new Rectangle();
        rectangle.x = x;
        rectangle.y = y;
        rectangle.width = largura;
        rectangle.height = altura;

        colisao = new Rectangle();
        colisao.set(rectangle);
        offsetX = 0;
        offsetY = 0;

    }

    public void draw(SpriteBatch batch) {
        batch.draw(imagem, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public boolean colidiuCom(Entidade outra) {
        return this.colisao.overlaps(outra.getColisao());
    }

    public Rectangle getColisao() {
        return colisao;
    }

    public void dispose() {
        imagem.dispose();
    }

    public float getX() {
        return rectangle.x;
    }

    public float getY() {
        return rectangle.y;
    }

    public float getLargura() {
        return rectangle.width;
    }

    public float getAltura() {
        return rectangle.height;
    }

    protected void atualizarColisao() {
        colisao.x = rectangle.x + this.offsetX;
        colisao.y = rectangle.y + this.offsetY;
    }

    public void definirHitboxColisao(float offsetX,
            float offsetY,
            float largura,
            float altura) {

        this.offsetX = offsetX;
        this.offsetY = offsetY;

        colisao.width = largura;
        colisao.height = altura;

        atualizarColisao();
    }

    public void mover(float deltaX, float deltaY) {
        rectangle.x += deltaX;
        rectangle.y += deltaY;

        atualizarColisao();
    }

    public void setPosicao(float x, float y) {
        rectangle.x = x;
        rectangle.y = y;

        atualizarColisao();
    }

    public void atualizar(float dt) {
    }

}
