package telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

//import entidades.*;

public class TelaFundo extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture imagemFundo;
    private Texture imagemChao;
    private float xChao, xFundo, velocidade = 200;

    private TelaMenu telaMenu;
    private TelaGameOver telaGameOver;
    //private Passaro passaro;

    //cria a tela de fundo e seus adicionais
    @Override
    public void create() {
        batch = new SpriteBatch();
        imagemFundo = new Texture(Gdx.files.internal("assets/sprites/background-day.png"));
        imagemChao = new Texture(Gdx.files.internal("assets/sprites/base.png"));
        xChao = 0;
        xFundo = 0;
        telaMenu = new TelaMenu(batch);
        telaGameOver = new TelaGameOver(batch);
        //passaro = new Passaro(100, 300);
    }

    //renderiza a tela de fundo e seus adicionais
    @Override
    public void render() {
        Gdx.gl.glClearColor(1, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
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

        //passaro.update();
        desenhar();
        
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
        //passaro.draw(batch);
        telaGameOver.desenhar();
        batch.end();
    }

    //verifica se o jogo terminou para desenhar a tela de game over
    public void verificaJogoTerminou(boolean terminou) {
        if (terminou) {
            telaGameOver.jogoTerminou();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        imagemFundo.dispose(); 
        imagemChao.dispose();
        telaMenu.dispose();
        telaGameOver.dispose();
    }
}
