package com.flappybird.acoes;

import java.util.ArrayList;
import com.flappybird.entidades.Entidade;
import com.flappybird.entidades.Chao;
import com.flappybird.entidades.Cano;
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

    public boolean colidiuComCano(ArrayList<Entidade> entidades) {

        Passaro passaro = null;

        for (Entidade entidade : entidades) {
            if (entidade instanceof Passaro) {
                passaro = (Passaro) entidade;
                break;
            }
        }

        if (passaro == null) {
            return false;
        }

        for (Entidade entidade : entidades) {
            if (entidade instanceof Cano) {
                if (passaro.colidiuCom(entidade)) {
                    return true;
                }
            }
        }

        return false;
    }


}
