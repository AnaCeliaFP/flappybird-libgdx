package com.flappybird.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.flappybird.entidades.*;

public class TelaFundo extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture imagemFundo;
    private Texture imagemChao;
    private float xChao, xFundo, velocidade = 200;

    private TelaMenu telaMenu;
    private TelaGameOver telaGameOver;
    private Passaro passaro;

    //cria a tela de fundo e seus adicionais
    @Override
    public void create() {
        this.batch = new SpriteBatch();
        this.imagemFundo = new Texture(Gdx.files.internal("sprites/background-day.png"));
        this.imagemChao = new Texture(Gdx.files.internal("sprites/base.png"));
        this.xChao = 0;
        this.xFundo = 0;
        this.telaMenu = new TelaMenu(batch);
        this.telaGameOver = new TelaGameOver(batch);
        this.passaro = new Passaro(600, 260);
    }

    //renderiza a tela de fundo e seus adicionais
    @Override
    public void render() {
        Gdx.gl.glClearColor(1, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        verificaImagemFundo();
        if(telaMenu.jogoComecou()) {
            passaro.update();
        }
        desenhar();
    }

    // Cria o efeito de movimento do chão e do fundo
    private void verificaImagemFundo() {
        xChao -= velocidade * Gdx.graphics.getDeltaTime();
        xFundo -= velocidade * Gdx.graphics.getDeltaTime();
        float larguraTela = Gdx.graphics.getWidth();

        // Verifica se o chão e o fundo sairam completamente da tela  
        if (xChao <= -larguraTela) { 
            xChao = 0;
        }

        if (xFundo <= -larguraTela) {
            xFundo = 0;
        }
    }

    private void desenhar() {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        batch.begin();

        batch.draw(imagemFundo, xFundo, 0, larguraTela, alturaTela);
        batch.draw(imagemFundo, xFundo + larguraTela, 0, larguraTela, alturaTela);

        batch.draw(imagemChao, xChao, 0, larguraTela, alturaTela);
        batch.draw(imagemChao, xChao + larguraTela, 0, larguraTela, alturaTela);        
        
        telaMenu.desenhar();
        passaro.draw(batch);
        telaGameOver.desenhar();
        batch.end();
    }

    @Override
    public void dispose() {
        this.batch.dispose();
        this.imagemFundo.dispose(); 
        this.imagemChao.dispose();
        this.telaMenu.dispose();
        this.telaGameOver.dispose();
    }
}
