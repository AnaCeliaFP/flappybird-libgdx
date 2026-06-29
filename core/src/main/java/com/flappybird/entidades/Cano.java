package com.flappybird.entidades;

public class Cano extends Entidade {

    private float velocidade;
    private boolean pontuado = false;
    private boolean canoDeBaixo;

    public Cano(String arquivoImagem,
            float x,
            float y,
            float largura,
            float altura,
            float velocidade,
            boolean canoDeBaixo) {

        super(arquivoImagem, x, y, largura, altura);
        this.velocidade = velocidade;
        this.canoDeBaixo = canoDeBaixo;

        definirHitboxColisao(largura * 0.475f, 170, largura * 0.05f, altura - 340);

    }

    @Override
    public void atualizar(float dt) {
        mover(-velocidade * dt, 0);
    }

    public void setVelocidade(float velocidade) {
        this.velocidade = velocidade;
    }

    public boolean foiPontuado() {
        return pontuado;
    }

    public void setPontuado(boolean pontuado) {
        this.pontuado = pontuado;
    }

    public boolean isCanoDeBaixo() {
        return canoDeBaixo;
    }

}