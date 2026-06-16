package src.telas;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;


public class TelaMenu {

    public static void main(String[] args) {
        new LwjglApplication(new TelaFundo(), "Flappy Bird", 1500, 900, false);
		System.setProperty("org.lwjgl.opengl.Display.allowSoftwareOpenGL", "true");
    }
}