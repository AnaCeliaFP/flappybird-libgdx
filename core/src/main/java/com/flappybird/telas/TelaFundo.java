package com.flappybird.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.flappybird.entidades.Chao;
import com.flappybird.entidades.Passaro;

public class TelaFundo extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture imagemFundo;
    private float xFundo, velocidade = 200;

    private TelaMenu telaMenu;
    private TelaGameOver telaGameOver;
    private Passaro passaro;
    private Chao chao;
    private boolean jogoAcabou = false;

    // cria a tela de fundo e seus adicionais
    @Override
    public void create() {
        this.batch = new SpriteBatch();
        this.imagemFundo = new Texture(Gdx.files.internal("sprites/background-day.png"));
        this.xFundo = 0;
        chao = new Chao("sprites/base.png", 0, Gdx.graphics.getWidth(), 100,200);
        this.telaMenu = new TelaMenu(batch);
        this.telaGameOver = new TelaGameOver(batch);
        this.passaro = new Passaro(600, 350);
    }

    // renderiza a tela de fundo e seus adicionais
    @Override
    public void render() {
        Gdx.gl.glClearColor(1, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        verificaImagemFundo();


        if (telaMenu.jogoComecou() && !jogoAcabou) {
            passaro.update();
            chao.atualizar(Gdx.graphics.getDeltaTime());
        

        //verifica a colisão com o chão
        if (chao.colidiuCom(passaro)){
            jogoAcabou = true;
            telaGameOver.jogoTerminou();
        }
    }

    if (jogoAcabou && telaGameOver.deveReiniciar()){
        reiniciarJogo();
    }

    desenhar();
}

    // Cria o efeito de movimento do chão e do fundo
    private void verificaImagemFundo() {
        xFundo -= velocidade * Gdx.graphics.getDeltaTime();
        float larguraTela = Gdx.graphics.getWidth();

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
        chao.draw(batch);

        telaMenu.desenhar();

        if(passaro != null){
            passaro.draw(batch);
        }

        telaGameOver.desenhar();
        batch.end();
    }

    private void reiniciarJogo() {
        jogoAcabou = false;
        telaGameOver.resetar();
        passaro = new Passaro(600, 350);
    }
    
    @Override
    public void dispose() {
        this.batch.dispose();
        this.imagemFundo.dispose();
        this.chao.dispose();
        this.telaMenu.dispose();
        this.telaGameOver.dispose();
    }
}
