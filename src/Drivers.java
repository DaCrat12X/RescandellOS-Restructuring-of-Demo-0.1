import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;

public class Drivers {
    //music
    public String music(File file,URL url,boolean isTest){
        try {
            AudioInputStream stream;
            if (file != null) {
               stream = AudioSystem.getAudioInputStream(file);
            } else {
                stream = AudioSystem.getAudioInputStream(url);
            }

            Clip clip = AudioSystem.getClip();
            clip.open(stream);
            clip.start();

            if (isTest) {
                clip.stop();
            }
        } catch (Exception err) {
           return "ERROR:"+err.getMessage();
        }

        return "Music instance.";
    }

    //KeyBoard
    public void key(){
        try {
            KeyboardFocusManager focusManager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
            focusManager.addKeyEventDispatcher(new KeyEventDispatcher() {
                @Override
                public boolean dispatchKeyEvent(KeyEvent e) {
                    if (e.getID() == KeyEvent.KEY_PRESSED) {
                        OSMain.keySave = e.getKeyCode();
                    }
                    return false;
                }
            });
        } catch (Exception err) {
            System.out.println(err.getMessage());
        }
    }
}
