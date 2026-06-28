package com.flappybird.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TelaFundo{
    private Texture imagemFundo;
    private Texture imagemDia;
    private Texture imagemNoite;
    private float xFundo, velocidade = 200;
/*
    private TelaMenu telaMenu;
    private TelaGameOver telaGameOver;
    private Passaro passaro;
    private Chao chao;
    private boolean jogoAcabou = false;
    private ColisoesAcao colisoesAcao;
    private Music musicaFundo;
    private Pontuacao pont;
*/

    public TelaFundo() {
        imagemDia = new Texture(Gdx.files.internal("sprites/background-day.png"));
        imagemNoite = new Texture(Gdx.files.internal("sprites/background-night.png"));

        imagemFundo = imagemNoite;
        xFundo = 0;
    }

    public void atualizar() {
        xFundo -= velocidade * Gdx.graphics.getDeltaTime();
        float larguraTela = Gdx.graphics.getWidth();

        if (xFundo <= -larguraTela) {
            xFundo = 0;
        }
    }

   
    /*
    // cria a tela de fundo e seus adicionais
    @Override
    public void create() {
        this.batch = new SpriteBatch();
        this.imagemDia = new Texture(Gdx.files.internal("sprites/background-day.png"));
        this.imagemNoite = new Texture(Gdx.files.internal("sprites/background-night.png"));
        this.xFundo = 0;

        chao = new Chao(0, Gdx.graphics.getWidth());
        this.telaMenu = new TelaMenu(batch);
        this.telaGameOver = new TelaGameOver(batch);
        colisoesAcao = new ColisoesAcao();
        this.passaro = null;
        musicaFundo = Gdx.audio.newMusic(Gdx.files.internal("audio/musica_fundo.mp3"));
        musicaFundo.setLooping(true);
        musicaFundo.play();
        pont = new Pontuacao();

    }

    // renderiza a tela de fundo e seus adicionais
    @Override
    public void render() {
        Gdx.gl.glClearColor(1, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        verificaImagemFundo();

        if (telaMenu.jogoComecou() && !jogoAcabou) {

            if (passaro == null) {
                passaro = new Passaro(560, 260);
            }
            
            passaro.pular();
            chao.atualizar(Gdx.graphics.getDeltaTime());
        

            //verifica a colisão com o chão
            if (colisoesAcao.colidiuComChao(passaro, chao)) {
                jogoAcabou = true;
                telaGameOver.jogoTerminou();
                musicaFundo.stop();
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
*/
    public void draw(SpriteBatch batch) {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        batch.draw(imagemFundo, xFundo, 0, larguraTela, alturaTela);
        batch.draw(imagemFundo, xFundo + larguraTela, 0, larguraTela, alturaTela);
        
        
        /*chao.draw(batch);

        telaMenu.desenhar();

        if(passaro != null){
            passaro.draw(batch);
        }

        telaGameOver.desenhar();
        pont.draw(batch);
        batch.end();
        */
    }
/*
    private void reiniciarJogo() {
        jogoAcabou = false;
        telaGameOver.resetar();
        passaro = null;
        musicaFundo.play();
        pont.resetar();
    }
*/
    public void dispose() {
        //this.batch.dispose();
        this.imagemFundo.dispose();
        this.imagemDia.dispose();
        this.imagemNoite.dispose();
        //this.chao.dispose();
        //this.telaMenu.dispose();
        //this.telaGameOver.dispose();
        //this.musicaFundo.dispose();
        //this.pont.dispose();
    }
}
