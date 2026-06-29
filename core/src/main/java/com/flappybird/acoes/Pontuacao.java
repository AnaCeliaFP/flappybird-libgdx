package com.flappybird.acoes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Pontuacao {
    private int pontos;
    private int pontoAtual;
    private int maiorPontuacao;
    private boolean primeiroJogo = true;

    private Texture[] numeros;
    private Texture medalhaOuro;
    private Texture medalhaPrata;
    private Texture medalhaBronze;

    public Pontuacao() {
        pontos = 0;
        numeros = new Texture[10];

        for (int i = 0; i < 10; i++) {
            numeros[i] = new Texture(Gdx.files.internal("sprites/" + i + ".png"));
        }

        medalhaOuro = new Texture(Gdx.files.internal("sprites/medalhaOuro.png"));
        medalhaPrata = new Texture(Gdx.files.internal("sprites/medalhaPrata.png"));
        medalhaBronze = new Texture(Gdx.files.internal("sprites/medalhaBronze.png"));
    }

    public void adicionarPonto() {
        pontos++;
    }

    public int getPontos() {
        return pontos;
    }

    public void resetar() {
        pontos = 0;
    }

    // armazena o melhor valor feito pelo jogador
    public void guardaMelhor() {
        if (primeiroJogo) {
            maiorPontuacao = pontos;
            primeiroJogo = false;
        }
        if (pontos >= maiorPontuacao) {
            maiorPontuacao = pontos;
        }
    }

    // guarda o valor feito da partida atual para imprimir depois
    public void guardaAtual() {
        pontoAtual = pontos;
    }

    public void draw(SpriteBatch batch, boolean comecou, boolean acabou) {
        if (comecou && acabou) {
            desenharNumero(batch, pontos, (Gdx.graphics.getWidth() - Integer.toString(pontos).length() * 25) / 2,
                    Gdx.graphics.getHeight() - 120);
        }

        if (!acabou) {
            desenharNumero(batch, pontoAtual, Gdx.graphics.getWidth() - Integer.toString(pontoAtual).length() * 25 - 440,
                    Gdx.graphics.getHeight() / 2 + 30);
            desenharNumero(batch, maiorPontuacao,
                    Gdx.graphics.getWidth() - Integer.toString(maiorPontuacao).length() * 25 - 440,
                    Gdx.graphics.getHeight() / 2 - 85);
            desenharMedalha(batch);
        }
    }

    // desenha as imagens de cada numero
    private void desenharNumero(SpriteBatch batch, int valor, float x, float y) {
        String[] texto = Integer.toString(valor).split("");
        float larguraNumero = 25;

        for (int i = 0; i < texto.length; i++) {
            int numero = Integer.parseInt(texto[i]);
            batch.draw(numeros[numero], x + i * larguraNumero, y);
        }
    }

    // desenha as medalhas
    private void desenharMedalha(SpriteBatch batch) {
        float larguraTela = Gdx.graphics.getWidth();
        float alturaTela = Gdx.graphics.getHeight();

        if (pontoAtual >= 50) {
            batch.draw(medalhaOuro, 0, 0, larguraTela, alturaTela);
        } else if (pontoAtual >= 30) {
            batch.draw(medalhaPrata, 0, 0, larguraTela, alturaTela);
        } else if (pontoAtual >= 15) {
            batch.draw(medalhaBronze, 0, 0, larguraTela, alturaTela);
        }
    }

    public void dispose() {
        for (Texture numero : numeros) {
            numero.dispose();
        }
    }
}