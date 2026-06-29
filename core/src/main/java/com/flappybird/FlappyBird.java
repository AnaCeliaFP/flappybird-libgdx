package com.flappybird;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.flappybird.acoes.ColisoesAcao;
import com.flappybird.acoes.Pontuacao;
import com.flappybird.entidades.Cano;
import com.flappybird.entidades.Chao;
import com.flappybird.entidades.Entidade;
import com.flappybird.entidades.Passaro;
import com.flappybird.telas.TelaFundo;
import com.flappybird.telas.TelaGameOver;
import com.flappybird.telas.TelaMenu;

public class FlappyBird extends ApplicationAdapter {
    private SpriteBatch batch;
    private TelaFundo telaFundo;
    private TelaMenu telaMenu;
    private TelaGameOver telaGameOver;

    private ArrayList<Entidade> entidades;

    private long ultimoCano;

    private Pontuacao pontuacao;
    private ColisoesAcao colisoes;

    private Music musicaFundo;
    private Sound somPontuacao;
    private Sound somColisao;

    private boolean jogoAcabou = false;

    float velocidadeCanos = 250;

    private void spawnCanos() {

        float distanciaEntreCanos = 400f;

        long tempoEntreCanos = (long) ((distanciaEntreCanos / velocidadeCanos) * 1000000000L);

        if (System.nanoTime() - ultimoCano > tempoEntreCanos) {

            float larguraTela = Gdx.graphics.getWidth();
            float alturaTela = Gdx.graphics.getHeight();

            float espaco = 100;

            float larguraCano = 1100;
            float alturaCano = 800;

            float ajuste = 110;

            float aberturaMin = 180;
            float aberturaMax = alturaTela - 180 - espaco;

            float abertura = MathUtils.random(aberturaMin, aberturaMax);

            float x = larguraTela;

            float yCanoBaixo = abertura - alturaCano + ajuste;
            float yCanoCima = abertura + espaco - ajuste;

            entidades.add(new Cano("sprites/cano-cima.png",
                    x,
                    yCanoCima,
                    larguraCano,
                    alturaCano,
                    velocidadeCanos,
                    false));

            entidades.add(new Cano("sprites/cano-baixo.png",
                    x,
                    yCanoBaixo,
                    larguraCano,
                    alturaCano,
                    velocidadeCanos,
                    true));

            ultimoCano = System.nanoTime();
        }
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        telaFundo = new TelaFundo();
        telaMenu = new TelaMenu(batch);
        telaGameOver = new TelaGameOver(batch);
        pontuacao = new Pontuacao();
        colisoes = new ColisoesAcao();

        musicaFundo = Gdx.audio.newMusic(Gdx.files.internal("audio/musica_fundo.mp3"));
        musicaFundo.setLooping(true);
        musicaFundo.play();

        somPontuacao = Gdx.audio.newSound(Gdx.files.internal("audio/audio_point.mp3"));
        somColisao = Gdx.audio.newSound(Gdx.files.internal("audio/somColisao.mp3"));

        entidades = new ArrayList<>();
        entidades.add(new Chao(0, 0));
        entidades.add(new Chao(Gdx.graphics.getWidth(), 0));
    }

    // roda as principais funçoes do jgo
    public void seIniciado() {
        if (telaMenu.jogoComecou() && !jogoAcabou) {
            boolean existePassaro = false;
            for (Entidade entidade : entidades) {
                if (entidade instanceof Passaro) {
                    existePassaro = true;
                    break;
                }
                if(entidade instanceof Chao){
                    ((Chao) entidade).atualizar(Gdx.graphics.getDeltaTime());
                }
            }

            if (!existePassaro) {
                entidades.add(new Passaro(560, 260));
            }

            for (Entidade entidade : entidades) {
                if (entidade instanceof Passaro) {
                    ((Passaro) entidade).pular();
                }
            }

            spawnCanos();

            for (Entidade e : entidades) {
                e.atualizar(Gdx.graphics.getDeltaTime());
            }

            Passaro passaro = null;

            for (Entidade e : entidades) {
                if (e instanceof Passaro) {
                    passaro = (Passaro) e;
                    break;
                }
            }

            for (Entidade e : entidades) {
                if (e instanceof Cano) {
                    Cano c = (Cano) e;

                    if (c.isCanoDeBaixo() && !c.foiPontuado()) {

                        if (!c.foiPontuado() && passaro != null && c.getX() + (c.getLargura() / 2) < passaro.getX()) {
                            pontuacao.adicionarPonto();
                            c.setPontuado(true);
                            somPontuacao.play();
                        }
                    }
                }
            }

            int fase = pontuacao.getPontos() / 10;

            if (fase % 2 == 0) {
                velocidadeCanos = 250;
            } else {
                velocidadeCanos = 400;
            }

            for (Entidade e : entidades) {
                if (e instanceof Cano) {
                    ((Cano) e).setVelocidade(velocidadeCanos);
                }
            }

            for (Entidade entidade : entidades) {
                if (entidade instanceof Chao) {
                    if (colisoes.colidiuComChao(entidades, entidade) || colisoes.colidiuComCano(entidades)) {
                        jogoAcabou = true;
                        pontuacao.guardaMelhor();
                        pontuacao.guardaAtual();
                        telaGameOver.jogoTerminou();
                        musicaFundo.stop();
                        somColisao.play();
                    }
                }
            }
        }
    }

    public void draw() {
        batch.begin();

        telaFundo.draw(batch);

        for (Entidade entidade : entidades) {
            if(entidade instanceof Passaro || entidade instanceof Cano)
            entidade.draw(batch);
        }
        for (Entidade entidade : entidades) {
            if(entidade instanceof Chao)
            entidade.draw(batch);
        }
        telaMenu.draw(batch);
        telaGameOver.draw(batch);
        pontuacao.draw(batch, telaMenu.jogoComecou(), !jogoAcabou);

        batch.end();
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(1, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        seIniciado();
        telaFundo.atualizar(pontuacao.getPontos());
        draw();

        if (jogoAcabou && telaGameOver.deveReiniciar()) {
            reiniciarJogo();
        }

    }

    // reinicia os valores apos o gameOver;
    private void reiniciarJogo() {
        jogoAcabou = false;
        telaGameOver.resetar();
        telaFundo.resetar();
        musicaFundo.play();
        pontuacao.resetar();
        for (int i = 0; i < entidades.size(); i++) {
            if (entidades.get(i) instanceof Passaro) {
                entidades.remove(i);
                break;
            }
        }

        for (int i = 0; i < entidades.size(); i++) {
            if (entidades.get(i) instanceof Cano) {
                entidades.get(i).dispose();
                entidades.remove(i);
                i--;
            }
        }
        ultimoCano = System.nanoTime();
    }

    @Override
    public void dispose() {
        batch.dispose();
        telaFundo.dispose();
        telaMenu.dispose();
        telaGameOver.dispose();
        pontuacao.dispose();
        musicaFundo.dispose();
        somPontuacao.dispose();
        somColisao.dispose();
        for (Entidade entidade : entidades) {
            entidade.dispose();
        }
    }
}