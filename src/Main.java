package src;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import src.telas.*;

public class Main {

    public static void main(String[] args) {
        new LwjglApplication(new TelaFundo(), "Flappy Bird", 2048, 1024, false);
		System.setProperty("org.lwjgl.opengl.Display.allowSoftwareOpenGL", "true");
    }
}