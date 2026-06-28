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

    public Pontuacao() {

        pontos = 150;
        numeros = new Texture[10];

        for (int i = 0; i < 10; i++) {
            numeros[i] = new Texture(Gdx.files.internal("sprites/" + i + ".png"));
        }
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

    public void guardaMelhor(){
        if(primeiroJogo){
            maiorPontuacao = pontos;
            primeiroJogo = false;
        }
        if(pontos >= maiorPontuacao){
            maiorPontuacao = pontos;
        }
    }

    public void guardaAtual(){
        pontoAtual = pontos;
    }

    public void draw(SpriteBatch batch, boolean comecou, boolean acabou) {
        String[] textoNumero = Integer.toString(pontos).split("");
        String[] textoNumeroAtual = Integer.toString(pontoAtual).split("");
        String[] textoMaior = Integer.toString(maiorPontuacao).split("");
        float larguraNumero = 25;

        if(comecou && acabou){
            float x = (Gdx.graphics.getWidth() - textoNumero.length * larguraNumero) / 2;
            float y = Gdx.graphics.getHeight() - 120;

            for (int i = 0; i < textoNumero.length; i++) {
                int numero = Integer.parseInt(textoNumero[i]);
                batch.draw(numeros[numero], x + i * larguraNumero, y);
            }
        }

        if(!acabou){
            float x = (Gdx.graphics.getWidth() - textoNumeroAtual.length * larguraNumero) - 440;
            float y = Gdx.graphics.getHeight() / 2 - 85;
            float xM = (Gdx.graphics.getWidth() - textoMaior.length * larguraNumero) - 440;
            float yM = Gdx.graphics.getHeight() / 2 + 30;

            for (int i = 0; i < textoNumeroAtual.length; i++) {
                int numero = Integer.parseInt(textoNumeroAtual[i]);
                batch.draw(numeros[numero], x + i * larguraNumero, y);
            }

            for (int i = 0; i < textoMaior.length; i++) {
                int numero = Integer.parseInt(textoMaior[i]);
                batch.draw(numeros[numero], xM + i * larguraNumero, yM);
            }
        }
    }

    public void dispose() {
        for(Texture numero : numeros) {
            numero.dispose();
        }
    }
}