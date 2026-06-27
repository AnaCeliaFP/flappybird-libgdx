package com.flappybird.acoes;

import com.flappybird.entidades.Chao;
import com.flappybird.entidades.Passaro;

public class ColisoesAcao {
    public boolean colidiuComChao(Passaro passaro, Chao chao) {
        if (passaro == null) {
            return false;
        }

        return chao.colidiuCom(passaro);
    }
}
