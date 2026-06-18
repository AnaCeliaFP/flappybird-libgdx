package io.github.flappybird;

import com.badlogic.gdx.ApplicationAdapter;
import src.telas.TelaFundo;

public class Main extends ApplicationAdapter {
    private TelaFundo telaFundo;

    @Override
    public void create() {
        telaFundo = new TelaFundo();
        telaFundo.create();
    }

    @Override
    public void render() {
        telaFundo.render();
    }

    @Override
    public void dispose() {
        telaFundo.dispose();
    }
}
