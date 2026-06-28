package com.flappybird.acoes;

import java.util.ArrayList;
import com.flappybird.entidades.Entidade;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.flappybird.entidades.Chao;
import com.flappybird.entidades.Passaro;

public class ColisoesAcao {
    public boolean colidiuComChao(ArrayList<Entidade> entidades, Chao chao) {
        Passaro passaro = null;

        for (Entidade entidade : entidades) {
            if (entidade instanceof Passaro) {
                passaro = (Passaro) entidade;
            }
        }
        return chao.colidiuCom(passaro);
    }
}
