import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import telas.*;

public class Main {
    
    public static void main(String[] args) {
        System.setProperty("org.lwjgl.opengl.Display.allowSoftwareOpenGL", "true");
        new LwjglApplication(new TelaFundo(), "Flappy Bird", 2048, 1024, false);
    }
}